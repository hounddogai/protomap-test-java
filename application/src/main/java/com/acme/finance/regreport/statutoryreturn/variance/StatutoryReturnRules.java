package com.acme.finance.regreport.statutoryreturn.variance;

public final class StatutoryReturnRules {
    private StatutoryReturnRules() {}

    /** Starts a statutory return rule in status new. */
    public static StatutoryReturnRule newStatutoryReturnRule(String code, String name) {
        return new StatutoryReturnRule(code, name, 0, 0.0, false, "", "", 0, "", StatutoryReturnRuleStatus.NEW);
    }
}
