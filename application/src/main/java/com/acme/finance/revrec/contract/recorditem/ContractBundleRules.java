package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ContractBundleRules {
    private ContractBundleRules() {}

    public static ContractBundleValidator defaultContractBundleValidator() {
        return new ContractBundleValidator(
                new ArrayList<>(List.of(
                        new ContractBundleRequiredCodeRule("contract bundle needs a value"),
                        new ContractBundleRequiredNameRule("contract bundle needs a value"),
                        new ContractBundleTimezoneLengthRule(32))));
    }
}
