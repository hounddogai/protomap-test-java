package com.acme.finance.credit.limitbreach.preference;

public final class LimitBreachClaims {
    private LimitBreachClaims() {}

    /** Starts a limit breach claim in status draft. */
    public static LimitBreachClaim newLimitBreachClaim(String code, String name) {
        return new LimitBreachClaim(code, name, 0, 0.0, 0, "", 0.0, 0.0, LimitBreachClaimStatus.DRAFT);
    }
}
