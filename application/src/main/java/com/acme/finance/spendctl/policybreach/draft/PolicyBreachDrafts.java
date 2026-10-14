package com.acme.finance.spendctl.policybreach.draft;

public final class PolicyBreachDrafts {
    private PolicyBreachDrafts() {}

    /** Starts a policy breach draft in status idle. */
    public static PolicyBreachDraft newPolicyBreachDraft(String code, String name) {
        return new PolicyBreachDraft(code, name, "", "", "", 0, 0, 0.0, 0.0, "", 0.0, PolicyBreachDraftStatus.IDLE);
    }
}
