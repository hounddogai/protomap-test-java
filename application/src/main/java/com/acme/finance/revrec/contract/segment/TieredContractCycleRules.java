package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public final class TieredContractCycleRules {
    private TieredContractCycleRules() {}

    public static TieredContractCycleValidator defaultTieredContractCycleValidator() {
        return new TieredContractCycleValidator(
                new ArrayList<>(List.of(
                        new TieredContractCycleExternalRefLengthRule(80),
                        new TieredContractCycleAmountRangeRule(8.5, 3719.8),
                        new TieredContractCycleAllowedDescriptionRule(new ArrayList<>()),
                        new TieredContractCycleLabelLengthRule(1000),
                        new TieredContractCycleRequiredExternalRefRule("tiered contract cycle needs this field"))));
    }
}
