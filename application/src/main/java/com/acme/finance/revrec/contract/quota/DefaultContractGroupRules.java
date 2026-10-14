package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public final class DefaultContractGroupRules {
    private DefaultContractGroupRules() {}

    public static DefaultContractGroupValidator defaultDefaultContractGroupValidator() {
        return new DefaultContractGroupValidator(
                new ArrayList<>(List.of(
                        new DefaultContractGroupSummaryLengthRule(32),
                        new DefaultContractGroupRequiredExternalRefRule("default contract group needs a value"),
                        new DefaultContractGroupRatioRangeRule(4.7, 2733.1))));
    }
}
