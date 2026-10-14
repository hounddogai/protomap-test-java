package com.acme.finance.cashmgmt.liquidity.mapping;

public final class LiquidityAgreements {
    private LiquidityAgreements() {}

    /** Starts a liquidity agreement in status idle. */
    public static LiquidityAgreement newLiquidityAgreement(String code, String label) {
        return new LiquidityAgreement(code, label, 0.0, "", 0, false, 0, "", "", LiquidityAgreementStatus.IDLE);
    }
}
