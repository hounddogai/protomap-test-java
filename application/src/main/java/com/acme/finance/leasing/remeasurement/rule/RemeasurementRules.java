package com.acme.finance.leasing.remeasurement.rule;

public final class RemeasurementRules {
    private RemeasurementRules() {}

    /** Starts a remeasurement rule in status new. */
    public static RemeasurementRule newRemeasurementRule(String code, String title) {
        return new RemeasurementRule(code, title, 0.0, "", 0, "", 0, "", RemeasurementRuleStatus.NEW);
    }
}
