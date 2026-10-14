package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;

public final class CappedLiquidityAgreements {
    private CappedLiquidityAgreements() {}

    /** Starts a capped liquidity agreement in status open. */
    public static CappedLiquidityAgreement newCappedLiquidityAgreement(String code, String name) {
        return new CappedLiquidityAgreement(
                code,
                name,
                "",
                0.0,
                new ArrayList<>(),
                0.0,
                0,
                "",
                CappedLiquidityAgreementStatus.OPEN);
    }
}
