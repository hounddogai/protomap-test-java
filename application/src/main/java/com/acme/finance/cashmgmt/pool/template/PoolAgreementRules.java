package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public final class PoolAgreementRules {
    private PoolAgreementRules() {}

    public static PoolAgreementValidator defaultPoolAgreementValidator() {
        return new PoolAgreementValidator(
                new ArrayList<>(List.of(
                        new PoolAgreementRegionLengthRule(255),
                        new PoolAgreementCodeLengthRule(255),
                        new PoolAgreementTimezoneLengthRule(80),
                        new PoolAgreementRequiredCodeRule("pool agreement needs a value"),
                        new PoolAgreementBudgetRangeRule(9.4, 1142.6))));
    }
}
