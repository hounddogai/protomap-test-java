package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public final class PendingTaxLotSegmentRules {
    private PendingTaxLotSegmentRules() {}

    public static PendingTaxLotSegmentValidator defaultPendingTaxLotSegmentValidator() {
        return new PendingTaxLotSegmentValidator(
                new ArrayList<>(List.of(
                        new PendingTaxLotSegmentRequiredNameRule("pending tax lot segment needs an entry"),
                        new PendingTaxLotSegmentChecksumLengthRule(255),
                        new PendingTaxLotSegmentAllowedLocaleRule(new ArrayList<>(List.of("strict", "fallback"))),
                        new PendingTaxLotSegmentCodePrefixRule("Q"),
                        new PendingTaxLotSegmentCodeLengthRule(1000),
                        new PendingTaxLotSegmentTitleLengthRule(86400))));
    }
}
