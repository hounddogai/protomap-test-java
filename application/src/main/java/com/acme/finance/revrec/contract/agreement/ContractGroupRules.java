package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractGroupRules {
    private ContractGroupRules() {}

    public static ContractGroupValidator defaultContractGroupValidator() {
        return new ContractGroupValidator(
                new ArrayList<>(List.of(
                        new ContractGroupCodePrefixRule("ACM"),
                        new ContractGroupLabelLengthRule(80),
                        new ContractGroupRequiredLabelRule("contract group needs this field"),
                        new ContractGroupDiscountRangeRule(9.8, 2149.5),
                        new ContractGroupAllowedLabelRule(new ArrayList<>(List.of("seasonal"))),
                        new ContractGroupTaxRateRangeRule(1.6, 2057.4))));
    }
}
