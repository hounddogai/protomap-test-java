package com.acme.finance.fpna.driver.rule;

public final class DriverRules {
    private DriverRules() {}

    /** Starts a driver rule in status idle. */
    public static DriverRule newDriverRule(String code, String name) {
        return new DriverRule(code, name, "", "", 0.0, "", DriverRuleStatus.IDLE);
    }
}
