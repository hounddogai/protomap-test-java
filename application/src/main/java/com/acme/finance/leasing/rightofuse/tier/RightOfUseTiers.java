package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;

public final class RightOfUseTiers {
    private RightOfUseTiers() {}

    /** Starts a right of use tier in status requested. */
    public static RightOfUseTier newRightOfUseTier(String code, String name) {
        return new RightOfUseTier(
                code,
                name,
                "",
                "",
                0.0,
                0,
                0,
                "",
                new ArrayList<>(),
                0,
                0.0,
                RightOfUseTierStatus.REQUESTED);
    }
}
