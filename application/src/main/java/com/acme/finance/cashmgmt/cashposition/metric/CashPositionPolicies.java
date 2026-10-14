package com.acme.finance.cashmgmt.cashposition.metric;

public final class CashPositionPolicies {
    private CashPositionPolicies() {}

    /** Starts a cash position policy in status open. */
    public static CashPositionPolicy newCashPositionPolicy(String code, String name) {
        return new CashPositionPolicy(code, name, "", 0.0, 0.0, "", false, "", CashPositionPolicyStatus.OPEN);
    }
}
