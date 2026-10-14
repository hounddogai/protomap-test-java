package com.acme.finance.spendctl.policybreach.mapping;

public final class PolicyBreachMappings {
    private PolicyBreachMappings() {}

    /** Starts a policy breach mapping in status draft. */
    public static PolicyBreachMapping newPolicyBreachMapping(String code, String title) {
        return new PolicyBreachMapping(code, title, "", 0.0, 0, 0.0, "", PolicyBreachMappingStatus.DRAFT);
    }
}
