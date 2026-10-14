package com.acme.finance.taxops.provision.agreement;

public final class ProvisionMappings {
    private ProvisionMappings() {}

    /** Starts a provision mapping in status idle. */
    public static ProvisionMapping newProvisionMapping(String code, String name) {
        return new ProvisionMapping(code, name, "", "", false, 0.0, 0.0, "", 0.0, ProvisionMappingStatus.IDLE);
    }
}
