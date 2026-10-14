package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;

public final class ProvisionBundles {
    private ProvisionBundles() {}

    /** Starts a provision bundle in status planned. */
    public static ProvisionBundle newProvisionBundle(String code, String label) {
        return new ProvisionBundle(code, label, 0, 0.0, 0.0, new ArrayList<>(), ProvisionBundleStatus.PLANNED);
    }
}
