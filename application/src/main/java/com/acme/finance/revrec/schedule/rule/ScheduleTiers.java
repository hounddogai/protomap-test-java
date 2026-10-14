package com.acme.finance.revrec.schedule.rule;

import java.util.HashMap;

public final class ScheduleTiers {
    private ScheduleTiers() {}

    /** Starts a schedule tier in status planned. */
    public static ScheduleTier newScheduleTier(String code, String name) {
        return new ScheduleTier(
                code,
                name,
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                0,
                new HashMap<>(),
                ScheduleTierStatus.PLANNED);
    }
}
