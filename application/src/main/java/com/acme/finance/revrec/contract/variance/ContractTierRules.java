package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;

public final class ContractTierRules {
    private ContractTierRules() {}

    public static ContractTierValidator defaultContractTierValidator() {
        return new ContractTierValidator(
                new ArrayList<>(List.of(
                        new ContractTierWeightRangeRule(1.0, 2696.1),
                        new ContractTierValueDateRangeRule(86400, 86400),
                        new ContractTierCodePrefixRule("OPS"),
                        new ContractTierRequiredCodeRule("contract tier needs an entry"))));
    }
}
