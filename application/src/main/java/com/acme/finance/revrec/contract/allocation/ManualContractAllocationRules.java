package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ManualContractAllocationRules {
    private ManualContractAllocationRules() {}

    public static ManualContractAllocationValidator defaultManualContractAllocationValidator() {
        return new ManualContractAllocationValidator(
                new ArrayList<>(List.of(
                        new ManualContractAllocationCodePrefixRule("X"),
                        new ManualContractAllocationTenorDaysRangeRule(16, 64),
                        new ManualContractAllocationRequiredTitleRule("manual contract allocation needs this field"))));
    }
}
