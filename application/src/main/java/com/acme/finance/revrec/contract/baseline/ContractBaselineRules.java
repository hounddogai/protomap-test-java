package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public final class ContractBaselineRules {
    private ContractBaselineRules() {}

    public static ContractBaselineValidator defaultContractBaselineValidator() {
        return new ContractBaselineValidator(
                new ArrayList<>(List.of(
                        new ContractBaselineExposureRangeRule(0.4, 2983.6),
                        new ContractBaselineAllowedTitleRule(new ArrayList<>(List.of("pending"))),
                        new ContractBaselineRequiredSummaryRule("contract baseline needs an entry"),
                        new ContractBaselineCodeLengthRule(16),
                        new ContractBaselineRequiredTitleRule("contract baseline needs a value"))));
    }
}
