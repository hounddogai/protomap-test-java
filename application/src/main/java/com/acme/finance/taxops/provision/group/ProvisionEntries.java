package com.acme.finance.taxops.provision.group;

public final class ProvisionEntries {
    private ProvisionEntries() {}

    /** Starts a provision entry in status draft. */
    public static ProvisionEntry newProvisionEntry(String code, String title) {
        return new ProvisionEntry(code, title, false, 0.0, "", "", ProvisionEntryStatus.DRAFT);
    }
}
