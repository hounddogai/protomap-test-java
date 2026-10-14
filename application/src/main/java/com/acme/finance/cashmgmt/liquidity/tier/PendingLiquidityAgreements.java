package com.acme.finance.cashmgmt.liquidity.tier;

public final class PendingLiquidityAgreements {
    private PendingLiquidityAgreements() {}

    /** Starts a pending liquidity agreement in status open. */
    public static PendingLiquidityAgreement newPendingLiquidityAgreement(String code, String title) {
        return new PendingLiquidityAgreement(
                code,
                title,
                0.0,
                0.0,
                "",
                0,
                "",
                "",
                0,
                0.0,
                PendingLiquidityAgreementStatus.OPEN);
    }
}
