package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;

public final class LimitBreachTargets {
    private LimitBreachTargets() {}

    /** Starts a limit breach target in status open. */
    public static LimitBreachTarget newLimitBreachTarget(String code, String name) {
        return new LimitBreachTarget(
                code,
                name,
                "",
                0,
                "",
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                LimitBreachTargetStatus.OPEN);
    }
}
