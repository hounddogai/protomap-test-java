package com.acme.finance.cashmgmt.cashposition.exception;

public final class CashPositionClaims {
    private CashPositionClaims() {}

    /** Starts a cash position claim in status draft. */
    public static CashPositionClaim newCashPositionClaim(String code, String label) {
        return new CashPositionClaim(code, label, 0.0, 0.0, 0.0, 0, 0, 0, 0, CashPositionClaimStatus.DRAFT);
    }
}
