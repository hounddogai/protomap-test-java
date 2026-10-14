package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.HashMap;

public final class SweepRules {
    private SweepRules() {}

    /** Starts a sweep rule in status planned. */
    public static SweepRule newSweepRule(String code, String name) {
        return new SweepRule(code, name, new HashMap<>(), 0.0, 0.0, "", 0, 0, 0.0, 0, SweepRuleStatus.PLANNED);
    }
}
