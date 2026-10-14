package com.acme.finance.credit.exposure.segment;

public final class ExposureSlots {
    private ExposureSlots() {}

    /** Starts a exposure slot in status idle. */
    public static ExposureSlot newExposureSlot(String code, String label) {
        return new ExposureSlot(code, label, "", "", false, 0, 0.0, "", ExposureSlotStatus.IDLE);
    }
}
