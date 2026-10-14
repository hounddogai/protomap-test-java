package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractSegmentRules {
    private ContractSegmentRules() {}

    public static ContractSegmentValidator defaultContractSegmentValidator() {
        return new ContractSegmentValidator(
                new ArrayList<>(List.of(
                        new ContractSegmentTenorDaysRangeRule(64, 86400),
                        new ContractSegmentLabelLengthRule(120),
                        new ContractSegmentValueDateRangeRule(64, 1000))));
    }
}
