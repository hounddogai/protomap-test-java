package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPoolAgreementRules {
    private WeightedPoolAgreementRules() {}

    public static WeightedPoolAgreementValidator defaultWeightedPoolAgreementValidator() {
        return new WeightedPoolAgreementValidator(
                new ArrayList<>(List.of(
                        new WeightedPoolAgreementRequiredLabelRule("weighted pool agreement needs a value"),
                        new WeightedPoolAgreementLabelLengthRule(86400),
                        new WeightedPoolAgreementWindowDaysRangeRule(16, 16),
                        new WeightedPoolAgreementActiveGuardRule(1000))));
    }
}
