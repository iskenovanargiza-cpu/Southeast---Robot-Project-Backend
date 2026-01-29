package com.company.delivery.application.dto;

/**
 * Data transfer object representing an order.
 *
 * <p>This record is returned by order-related use cases. It provides a stable
 * API contract that is independent of the internal domain model structure.</p>
 *
 * <h2>Mapping</h2>
 * <p>Provide a static factory method to create from domain object:</p>
 * <pre>{@code
 * public static OrderDto from(Order order) {
 *     return new OrderDto(
 *         order.getId().value(),
 *         order.getStatus().name(),
 *         // ... other mappings
 *     );
 * }
 * }</pre>
 *
 * <h2>Architectural Notes</h2>
 * <ul>
 *   <li>This is an application-layer DTO</li>
 *   <li>Returned by use cases</li>
 *   <li>Consumed by infrastructure adapters</li>
 *   <li>Never expose domain objects directly</li>
 * </ul>
 *
 * <p><strong>TODO:</strong> Add fields when order model is defined.</p>
 *
 * @see com.company.delivery.domain.model.Order
 */
public record OrderDto(
    // ==========================================================================
    // PLACEHOLDER - No fields yet
    // ==========================================================================
    //
    // Future fields may include:
    // UUID id,
    // UUID customerId,
    // String status,
    // List<OrderItemDto> items,
    // BigDecimal totalAmount,
    // AddressDto deliveryAddress,
    // Instant createdAt,
    // Instant updatedAt
    // ==========================================================================
) {

    // ==========================================================================
    // PLACEHOLDER - Factory method
    // ==========================================================================
    //
    // public static OrderDto from(Order order) {
    //     return new OrderDto(
    //         order.getId().value(),
    //         order.getCustomerId().value(),
    //         order.getStatus().name(),
    //         // ... map other fields
    //     );
    // }
    // ==========================================================================

}
