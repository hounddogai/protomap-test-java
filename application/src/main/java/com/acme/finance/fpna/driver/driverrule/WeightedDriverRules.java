package com.acme.finance.fpna.driver.driverrule;

public final class WeightedDriverRules {
    private WeightedDriverRules() {}

    /** Starts a weighted driver rule in status created. */
    public static WeightedDriverRule newWeightedDriverRule(String code, String name) {
        return new WeightedDriverRule(code, name, 0.0, "", 0, 0, 0.0, "", WeightedDriverRuleStatus.CREATED);
    }
}
