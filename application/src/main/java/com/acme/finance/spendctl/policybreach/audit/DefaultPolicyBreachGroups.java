package com.acme.finance.spendctl.policybreach.audit;

public final class DefaultPolicyBreachGroups {
    private DefaultPolicyBreachGroups() {}

    /** Starts a default policy breach group in status draft. */
    public static DefaultPolicyBreachGroup newDefaultPolicyBreachGroup(String code, String label) {
        return new DefaultPolicyBreachGroup(code, label, 0.0, "", "", 0, 0, DefaultPolicyBreachGroupStatus.DRAFT);
    }
}
