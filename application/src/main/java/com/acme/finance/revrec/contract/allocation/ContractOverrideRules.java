package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ContractOverrideRules {
    private ContractOverrideRules() {}

    public static ContractOverrideValidator defaultContractOverrideValidator() {
        return new ContractOverrideValidator(
                new ArrayList<>(List.of(
                        new ContractOverrideRequiredCodeRule("contract override needs an entry"),
                        new ContractOverrideExposureRangeRule(4.7, 2192.9),
                        new ContractOverrideAllowedNameRule(new ArrayList<>(List.of("adaptive", "fallback", "capped"))),
                        new ContractOverrideCodeLengthRule(3600),
                        new ContractOverrideQuantityRangeRule(80, 86400))));
    }
}
