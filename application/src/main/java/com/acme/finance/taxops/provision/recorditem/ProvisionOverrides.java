package com.acme.finance.taxops.provision.recorditem;

import java.util.HashMap;

public final class ProvisionOverrides {
    private ProvisionOverrides() {}

    /** Starts a provision override in status draft. */
    public static ProvisionOverride newProvisionOverride(String code, String name) {
        return new ProvisionOverride(
                code,
                name,
                0,
                0,
                new HashMap<>(),
                0.0,
                "",
                0.0,
                false,
                false,
                ProvisionOverrideStatus.DRAFT);
    }
}
