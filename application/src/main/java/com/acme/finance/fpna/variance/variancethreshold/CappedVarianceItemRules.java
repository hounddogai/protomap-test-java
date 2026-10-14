package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public final class CappedVarianceItemRules {
    private CappedVarianceItemRules() {}

    public static CappedVarianceItemValidator defaultCappedVarianceItemValidator() {
        return new CappedVarianceItemValidator(
                new ArrayList<>(List.of(
                        new CappedVarianceItemAllowedCodeRule(new ArrayList<>(List.of("manual"))),
                        new CappedVarianceItemRequiredCodeRule("capped variance item needs a value"),
                        new CappedVarianceItemInvoiceRefLengthRule(32),
                        new CappedVarianceItemCodePrefixRule("REF"),
                        new CappedVarianceItemRequiredNameRule("capped variance item needs an entry"),
                        new CappedVarianceItemAttemptsRangeRule(1000, 1000))));
    }
}
