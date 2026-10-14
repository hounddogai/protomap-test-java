package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryContractRequestRules {
    private PrimaryContractRequestRules() {}

    public static PrimaryContractRequestValidator defaultPrimaryContractRequestValidator() {
        return new PrimaryContractRequestValidator(
                new ArrayList<>(List.of(
                        new PrimaryContractRequestRequiredSummaryRule("primary contract request needs this field"),
                        new PrimaryContractRequestRequiredNameRule("primary contract request needs an entry"),
                        new PrimaryContractRequestNameLengthRule(64),
                        new PrimaryContractRequestCodePrefixRule("OPS"))));
    }
}
