package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public final class FundAssignmentRules {
    private FundAssignmentRules() {}

    public static FundAssignmentValidator defaultFundAssignmentValidator() {
        return new FundAssignmentValidator(
                new ArrayList<>(List.of(
                        new FundAssignmentWeightRangeRule(6.3, 3212.9),
                        new FundAssignmentCodeLengthRule(120),
                        new FundAssignmentRequiredCodeRule("fund assignment needs this field"),
                        new FundAssignmentLabelLengthRule(3600))));
    }
}
