package com.acme.finance.leasing.remeasurement.slot;

public final class RemeasurementSlots {
    private RemeasurementSlots() {}

    /** Starts a remeasurement slot in status idle. */
    public static RemeasurementSlot newRemeasurementSlot(String code, String name) {
        return new RemeasurementSlot(code, name, "", "", "", 0, "", 0, 0.0, RemeasurementSlotStatus.IDLE);
    }
}
