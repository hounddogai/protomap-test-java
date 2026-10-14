package com.acme.finance.credit.covenant.metric;

import java.util.HashMap;

public final class CovenantRules {
    private CovenantRules() {}

    /** Starts a covenant rule in status proposed. */
    public static CovenantRule newCovenantRule(String code, String title) {
        return new CovenantRule(code, title, 0.0, 0.0, 0.0, 0, "", "", 0, new HashMap<>(), CovenantRuleStatus.PROPOSED);
    }
}
