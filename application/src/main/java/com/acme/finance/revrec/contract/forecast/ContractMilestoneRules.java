package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ContractMilestoneRules {
    private ContractMilestoneRules() {}

    public static ContractMilestoneValidator defaultContractMilestoneValidator() {
        return new ContractMilestoneValidator(
                new ArrayList<>(List.of(
                        new ContractMilestoneAllowedNameRule(new ArrayList<>()),
                        new ContractMilestoneBatchSizeRangeRule(3600, 3600),
                        new ContractMilestoneRequiredNameRule("contract milestone needs this field"),
                        new ContractMilestoneCodePrefixRule("ACM"),
                        new ContractMilestoneCodeLengthRule(32))));
    }
}
