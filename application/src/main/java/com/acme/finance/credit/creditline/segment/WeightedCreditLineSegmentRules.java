package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCreditLineSegmentRules {
    private WeightedCreditLineSegmentRules() {}

    public static WeightedCreditLineSegmentValidator defaultWeightedCreditLineSegmentValidator() {
        return new WeightedCreditLineSegmentValidator(
                new ArrayList<>(List.of(
                        new WeightedCreditLineSegmentRequiredFiscalPeriodRule("weighted credit line segment needs this field"),
                        new WeightedCreditLineSegmentCountryLengthRule(3600),
                        new WeightedCreditLineSegmentCodeLengthRule(80))));
    }
}
