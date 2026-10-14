package com.acme.finance.taxops.provision.provisionsummary;

public final class ProvisionSlots {
    private ProvisionSlots() {}

    /** Starts a provision slot in status open. */
    public static ProvisionSlot newProvisionSlot(String code, String label) {
        return new ProvisionSlot(code, label, "", "", 0, false, 0.0, ProvisionSlotStatus.OPEN);
    }
}
