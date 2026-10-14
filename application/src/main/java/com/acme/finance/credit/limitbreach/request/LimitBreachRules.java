package com.acme.finance.credit.limitbreach.request;

public final class LimitBreachRules {
    private LimitBreachRules() {}

    /** Starts a limit breach rule in status requested. */
    public static LimitBreachRule newLimitBreachRule(String code, String title) {
        return new LimitBreachRule(code, title, "", 0.0, 0, 0.0, 0, "", "", 0.0, LimitBreachRuleStatus.REQUESTED);
    }
}
