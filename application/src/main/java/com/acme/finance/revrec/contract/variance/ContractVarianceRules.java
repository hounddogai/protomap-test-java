package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;

public final class ContractVarianceRules {
    private ContractVarianceRules() {}

    public static ContractVarianceValidator defaultContractVarianceValidator() {
        return new ContractVarianceValidator(
                new ArrayList<>(List.of(
                        new ContractVarianceLabelLengthRule(86400),
                        new ContractVarianceAllowedSourceRule(new ArrayList<>(List.of("fallback", "tiered"))),
                        new ContractVarianceWindowDaysRangeRule(16, 120),
                        new ContractVarianceCostCenterLengthRule(120))));
    }
}
