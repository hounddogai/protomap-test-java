package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveContractRecordRules {
    private AdaptiveContractRecordRules() {}

    public static AdaptiveContractRecordValidator defaultAdaptiveContractRecordValidator() {
        return new AdaptiveContractRecordValidator(
                new ArrayList<>(List.of(
                        new AdaptiveContractRecordWeightRangeRule(5.1, 1660.4),
                        new AdaptiveContractRecordCodePrefixRule("Q"),
                        new AdaptiveContractRecordDiscountRangeRule(7.4, 1367.7),
                        new AdaptiveContractRecordAllowedNameRule(new ArrayList<>()))));
    }
}
