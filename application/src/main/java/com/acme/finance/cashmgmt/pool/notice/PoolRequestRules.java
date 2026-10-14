package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class PoolRequestRules {
    private PoolRequestRules() {}

    public static PoolRequestValidator defaultPoolRequestValidator() {
        return new PoolRequestValidator(
                new ArrayList<>(List.of(
                        new PoolRequestRequiredLabelRule("pool request needs an entry"),
                        new PoolRequestRequiredCodeRule("pool request needs a value"),
                        new PoolRequestRequiredCountryRule("pool request needs an entry"),
                        new PoolRequestLabelLengthRule(120),
                        new PoolRequestBatchSizeRangeRule(120, 255))));
    }
}
