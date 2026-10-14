package com.acme.finance.taxops.filing.filingentry;

public final class FilingSlots {
    private FilingSlots() {}

    /** Starts a filing slot in status open. */
    public static FilingSlot newFilingSlot(String code, String label) {
        return new FilingSlot(code, label, "", "", 0.0, "", 0, 0, FilingSlotStatus.OPEN);
    }
}
