package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineCheckpointRules {
    private CreditLineCheckpointRules() {}

    public static CreditLineCheckpointValidator defaultCreditLineCheckpointValidator() {
        return new CreditLineCheckpointValidator(
                new ArrayList<>(List.of(
                        new CreditLineCheckpointRequiredTitleRule("credit line checkpoint needs this field"),
                        new CreditLineCheckpointAmountRangeRule(0.1, 1961.4),
                        new CreditLineCheckpointSourceLengthRule(3600))));
    }
}
