package com.acme.finance.taxops.provision.group;

public final class ProvisionGroups {
    private ProvisionGroups() {}

    /** Starts a provision group in status new. */
    public static ProvisionGroup newProvisionGroup(String code, String title) {
        return new ProvisionGroup(code, title, 0.0, false, 0, "", 0.0, false, 0, ProvisionGroupStatus.NEW);
    }
}
