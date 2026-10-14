package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;

public final class LimitBreachMappings {
    private LimitBreachMappings() {}

    /** Starts a limit breach mapping in status new. */
    public static LimitBreachMapping newLimitBreachMapping(String code, String name) {
        return new LimitBreachMapping(
                code,
                name,
                0.0,
                0,
                0,
                "",
                "",
                "",
                0,
                new ArrayList<>(),
                false,
                LimitBreachMappingStatus.NEW);
    }
}
