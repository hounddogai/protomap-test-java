package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DistributionRecordRules {
    private DistributionRecordRules() {}

    public static DistributionRecordValidator defaultDistributionRecordValidator() {
        return new DistributionRecordValidator(
                new ArrayList<>(List.of(
                        new DistributionRecordRequiredCostCenterRule("distribution record needs a value"),
                        new DistributionRecordDiscountRangeRule(9.0, 1921.0),
                        new DistributionRecordRetriesRangeRule(16, 255),
                        new DistributionRecordCodeLengthRule(255),
                        new DistributionRecordNameLengthRule(80))));
    }
}
