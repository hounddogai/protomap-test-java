package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;

public final class CappedDriverOverrides {
    private CappedDriverOverrides() {}

    /** Starts a capped driver override in status new. */
    public static CappedDriverOverride newCappedDriverOverride(String code, String label) {
        return new CappedDriverOverride(
                code,
                label,
                0.0,
                "",
                "",
                0.0,
                0,
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                CappedDriverOverrideStatus.NEW);
    }
}
