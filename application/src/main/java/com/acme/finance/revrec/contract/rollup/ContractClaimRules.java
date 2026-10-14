package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ContractClaimRules {
    private ContractClaimRules() {}

    public static ContractClaimValidator defaultContractClaimValidator() {
        return new ContractClaimValidator(
                new ArrayList<>(List.of(
                        new ContractClaimTitleLengthRule(64),
                        new ContractClaimCodePrefixRule("ACM"),
                        new ContractClaimRequiredCodeRule("contract claim needs a value"),
                        new ContractClaimAllowedTitleRule(new ArrayList<>(List.of("regional", "capped"))),
                        new ContractClaimRequiredTitleRule("contract claim needs a value"),
                        new ContractClaimNotesLengthRule(64))));
    }
}
