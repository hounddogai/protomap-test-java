package com.acme.finance.taxops.withholding.template;

public final class FallbackWithholdingSlots {
    private FallbackWithholdingSlots() {}

    /** Starts a fallback withholding slot in status planned. */
    public static FallbackWithholdingSlot newFallbackWithholdingSlot(String code, String title) {
        return new FallbackWithholdingSlot(code, title, 0.0, "", 0.0, 0, "", FallbackWithholdingSlotStatus.PLANNED);
    }
}
