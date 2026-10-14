package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;

public final class LimitBreachProfiles {
    private LimitBreachProfiles() {}

    /** Starts a limit breach profile in status requested. */
    public static LimitBreachProfile newLimitBreachProfile(String code, String name) {
        return new LimitBreachProfile(
                code,
                name,
                0,
                0.0,
                0,
                "",
                new ArrayList<>(),
                "",
                "",
                "",
                LimitBreachProfileStatus.REQUESTED);
    }
}
