package com.acme.finance.credit.covenant.claim;

import java.util.HashMap;

public final class CovenantBundles {
    private CovenantBundles() {}

    /** Starts a covenant bundle in status created. */
    public static CovenantBundle newCovenantBundle(String code, String name) {
        return new CovenantBundle(code, name, "", "", new HashMap<>(), 0.0, CovenantBundleStatus.CREATED);
    }
}
