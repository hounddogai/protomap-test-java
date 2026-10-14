package com.acme.finance.spendctl.policybreach.breachforecast;

public final class PolicyBreachNotices {
    private PolicyBreachNotices() {}

    /** Starts a policy breach notice in status proposed. */
    public static PolicyBreachNotice newPolicyBreachNotice(String code, String title) {
        return new PolicyBreachNotice(code, title, "", "", 0, 0, PolicyBreachNoticeStatus.PROPOSED);
    }
}
