package com.company.delivery.application.dto;

/**
 * Command object for creating a new order.
 *
 * <p>This record encapsulates all input parameters required to create an order.
 * It is passed to the {@link com.company.delivery.application.port.input.CreateOrderUseCase}.</p>
 *
 * <h2>Validation</h2>
 * <p>Add Jakarta validation annotations when fields are defined.</p>
 *
 * <h2>Architectural Notes</h2>
 * <ul>
 *   <li>This is an application-layer DTO</li>
 *   <li>Created by infrastructure adapters (controllers)</li>
 *   <li>Consumed by use cases</li>
 *   <li>Independent of HTTP request format</li>
 * </ul>
 *
 * <p><strong>TODO:</strong> Add fields when order creation requirements are defined.</p>
 *
 * @see com.company.delivery.application.port.input.CreateOrderUseCase
 */
public record CreateOrderCommand(
    // ==========================================================================
    // PLACEHOLDER - No fields yet
    // ==========================================================================
    //
    // Future fields may include:
    // @NotNull UUID customerId,
    // @NotEmpty List<OrderItemDto> items,
    // @NotNull AddressDto deliveryAddress,
    // String specialInstructions
    // ==========================================================================
) {

}
