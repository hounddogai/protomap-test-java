package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public final class CappedReceiptScoreRules {
    private CappedReceiptScoreRules() {}

    public static CappedReceiptScoreValidator defaultCappedReceiptScoreValidator() {
        return new CappedReceiptScoreValidator(
                new ArrayList<>(List.of(
                        new CappedReceiptScoreRequiredRegionRule("capped receipt score needs a value"),
                        new CappedReceiptScoreRegionLengthRule(32),
                        new CappedReceiptScoreRequiredNameRule("capped receipt score needs an entry"),
                        new CappedReceiptScoreNameLengthRule(120))));
    }
}
