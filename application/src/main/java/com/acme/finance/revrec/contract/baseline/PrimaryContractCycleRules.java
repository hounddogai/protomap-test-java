package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryContractCycleRules {
    private PrimaryContractCycleRules() {}

    public static PrimaryContractCycleValidator defaultPrimaryContractCycleValidator() {
        return new PrimaryContractCycleValidator(
                new ArrayList<>(List.of(
                        new PrimaryContractCycleRequiredTitleRule("primary contract cycle needs an entry"),
                        new PrimaryContractCycleRequiredCurrencyRule("primary contract cycle needs a value"),
                        new PrimaryContractCycleNameLengthRule(32),
                        new PrimaryContractCycleTitleLengthRule(120),
                        new PrimaryContractCycleRequiredNameRule("primary contract cycle needs this field"),
                        new PrimaryContractCycleArchivedGuardRule(9.8))));
    }
}
