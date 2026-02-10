package com.company.delivery.domain.model;

import com.company.delivery.domain.valueobject.OrderId;

import java.util.List;

/**
 * Represents an order in the delivery system.
 *
 * <p>This is an aggregate root for the Order bounded context. It encapsulates
 * all business rules related to order lifecycle management.</p>
 *
 * <h2>Business Rules (Placeholder)</h2>
 * <ul>
 *   <li>An order must have at least one item</li>
 *   <li>Only pending orders can be confirmed</li>
 *   <li>Only confirmed orders can be dispatched</li>
 *   <li>Cancelled orders cannot be modified</li>
 * </ul>
 *
 * <h2>Architectural Notes</h2>
 * <p>This class must remain a pure Java object with NO framework dependencies.
 * Persistence is handled by a separate JPA entity in the infrastructure layer.</p>
 *
 * <p><strong>TODO:</strong> Implement business logic when requirements are finalized.</p>
 *
 * @see com.company.delivery.domain.valueobject.OrderId
 * @see com.company.delivery.domain.repository.OrderRepository
 */

    // ==========================================================================
    // PLACEHOLDER - No implementation yet
    // ==========================================================================
    //
    // Future fields may include:
    // - OrderId id
    // - CustomerId customerId
    // - List<OrderItem> items
    // - OrderStatus status
    // - Money totalAmount
    // - Address deliveryAddress
    // - Instant createdAt
    // - Instant updatedAt
    //
    // Future methods may include:
    // - confirm()
    // - cancel()
    // - addItem(OrderItem item)
    // - removeItem(OrderItemId itemId)
    // - calculateTotal()
    // ==========================================================================

public class Order {
        private OrderId id;
        private long customerId;
        List<String> items;;
        private OrderStatus status;

        public Order(OrderId id,long customerId,List<String> items) {
            this.id = id;
            this.customerId = customerId;
            this.items = items;
            this.status = OrderStatus.PAID;
        }

        public void markOutForDelivery() {
            if (status != OrderStatus.PAID) {
                throw new IllegalStateException("Order must be PAID before delivery");
            }
            this.status = OrderStatus.OUT_FOR_DELIVERY;
        }

        public void markDelivered() {
            if (status != OrderStatus.OUT_FOR_DELIVERY) {
                throw new IllegalStateException("Order must be out for delivery");
            }
            this.status = OrderStatus.DELIVERED;
        }

        public OrderId getId() {
            return id;
        }

        public long getCustomerID() {
            return customerId;
        }

        public List<String> getItems() {
            return items;
        }

        public OrderStatus getStatus() {
            return status;
        }
    }

