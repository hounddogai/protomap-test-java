package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RegionalRightOfUseMappingRules {
    private RegionalRightOfUseMappingRules() {}

    public static RegionalRightOfUseMappingValidator defaultRegionalRightOfUseMappingValidator() {
        return new RegionalRightOfUseMappingValidator(
                new ArrayList<>(List.of(
                        new RegionalRightOfUseMappingBudgetRangeRule(2.4, 723.2),
                        new RegionalRightOfUseMappingRequiredLabelRule("regional right of use mapping needs an entry"),
                        new RegionalRightOfUseMappingCodeLengthRule(1000),
                        new RegionalRightOfUseMappingLabelLengthRule(86400),
                        new RegionalRightOfUseMappingRequiredCodeRule("regional right of use mapping needs this field"),
                        new RegionalRightOfUseMappingCodePrefixRule("Q"))));
    }
}
