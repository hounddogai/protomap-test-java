package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachLedgerRules {
    private LimitBreachLedgerRules() {}

    public static LimitBreachLedgerValidator defaultLimitBreachLedgerValidator() {
        return new LimitBreachLedgerValidator(
                new ArrayList<>(List.of(
                        new LimitBreachLedgerLabelLengthRule(32),
                        new LimitBreachLedgerTimezoneLengthRule(64),
                        new LimitBreachLedgerRateRangeRule(0.0, 1878.4))));
    }
}
