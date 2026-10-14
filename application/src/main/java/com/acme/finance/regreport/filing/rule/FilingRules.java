package com.acme.finance.regreport.filing.rule;

import java.util.ArrayList;

public final class FilingRules {
    private FilingRules() {}

    /** Starts a filing rule in status new. */
    public static FilingRule newFilingRule(String code, String name) {
        return new FilingRule(code, name, new ArrayList<>(), 0, 0.0, 0, "", "", 0.0, "", FilingRuleStatus.NEW);
    }
}
