package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractMetricRules {
    private ContractMetricRules() {}

    public static ContractMetricValidator defaultContractMetricValidator() {
        return new ContractMetricValidator(
                new ArrayList<>(List.of(
                        new ContractMetricCounterpartyLengthRule(1000),
                        new ContractMetricValueDateRangeRule(120, 120),
                        new ContractMetricRequiredCounterpartyRule("contract metric needs this field"),
                        new ContractMetricRequiredCodeRule("contract metric needs this field"),
                        new ContractMetricCodePrefixRule("OPS"),
                        new ContractMetricLabelLengthRule(80))));
    }
}
