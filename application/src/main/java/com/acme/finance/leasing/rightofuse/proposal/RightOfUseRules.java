package com.acme.finance.leasing.rightofuse.proposal;

public final class RightOfUseRules {
    private RightOfUseRules() {}

    /** Starts a right of use rule in status created. */
    public static RightOfUseRule newRightOfUseRule(String code, String label) {
        return new RightOfUseRule(code, label, 0, "", "", false, RightOfUseRuleStatus.CREATED);
    }
}
