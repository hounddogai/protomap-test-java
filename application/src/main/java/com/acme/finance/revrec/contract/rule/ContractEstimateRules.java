package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.List;

public final class ContractEstimateRules {
    private ContractEstimateRules() {}

    public static ContractEstimateValidator defaultContractEstimateValidator() {
        return new ContractEstimateValidator(
                new ArrayList<>(List.of(
                        new ContractEstimateAllowedOwnerIdRule(new ArrayList<>()),
                        new ContractEstimateOwnerIdLengthRule(80),
                        new ContractEstimateRequiredCostCenterRule("contract estimate needs a value"),
                        new ContractEstimateCodePrefixRule("OPS"),
                        new ContractEstimateCostCenterLengthRule(32))));
    }
}
