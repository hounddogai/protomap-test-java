package com.acme.finance.closeops.periodclose.rollup;

import java.util.HashMap;

public final class PeriodCloseRollups {
    private PeriodCloseRollups() {}

    /** Starts a period close rollup in status requested. */
    public static PeriodCloseRollup newPeriodCloseRollup(String code, String name) {
        return new PeriodCloseRollup(
                code,
                name,
                "",
                "",
                new HashMap<>(),
                "",
                0,
                "",
                0,
                0,
                0.0,
                PeriodCloseRollupStatus.REQUESTED);
    }
}
