package com.acme.finance.investor.fund.fundmetric;

import java.util.HashMap;

public final class CappedFundTargets {
    private CappedFundTargets() {}

    /** Starts a capped fund target in status draft. */
    public static CappedFundTarget newCappedFundTarget(String code, String title) {
        return new CappedFundTarget(
                code,
                title,
                0.0,
                0,
                0.0,
                0,
                0,
                0.0,
                "",
                "",
                new HashMap<>(),
                CappedFundTargetStatus.DRAFT);
    }
}
