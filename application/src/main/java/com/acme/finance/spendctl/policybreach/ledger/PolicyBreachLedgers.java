package com.acme.finance.spendctl.policybreach.ledger;

public final class PolicyBreachLedgers {
    private PolicyBreachLedgers() {}

    /** Starts a policy breach ledger in status open. */
    public static PolicyBreachLedger newPolicyBreachLedger(String code, String name) {
        return new PolicyBreachLedger(code, name, 0, "", 0.0, 0.0, false, 0.0, "", PolicyBreachLedgerStatus.OPEN);
    }
}
