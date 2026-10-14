package com.acme.finance.leasing.rightofuse.userollup;

import java.util.HashMap;

public final class RightOfUsePolicies {
    private RightOfUsePolicies() {}

    /** Starts a right of use policy in status new. */
    public static RightOfUsePolicy newRightOfUsePolicy(String code, String title) {
        return new RightOfUsePolicy(
                code,
                title,
                0.0,
                "",
                "",
                0,
                new HashMap<>(),
                "",
                "",
                "",
                RightOfUsePolicyStatus.NEW);
    }
}
