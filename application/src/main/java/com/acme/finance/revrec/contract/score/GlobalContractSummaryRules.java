package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public final class GlobalContractSummaryRules {
    private GlobalContractSummaryRules() {}

    public static GlobalContractSummaryValidator defaultGlobalContractSummaryValidator() {
        return new GlobalContractSummaryValidator(
                new ArrayList<>(List.of(
                        new GlobalContractSummaryCurrencyLengthRule(3600),
                        new GlobalContractSummaryLabelLengthRule(1000),
                        new GlobalContractSummaryCodeLengthRule(32),
                        new GlobalContractSummaryPhoneLengthRule(16),
                        new GlobalContractSummaryRequiredCodeRule("global contract summary needs a value"))));
    }
}
