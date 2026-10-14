package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnAuditRules {
    private TaxReturnAuditRules() {}

    public static TaxReturnAuditValidator defaultTaxReturnAuditValidator() {
        return new TaxReturnAuditValidator(
                new ArrayList<>(List.of(
                        new TaxReturnAuditCurrencyLengthRule(86400),
                        new TaxReturnAuditLocaleLengthRule(255),
                        new TaxReturnAuditInterestRateRangeRule(4.0, 731.6),
                        new TaxReturnAuditCodePrefixRule("OPS"),
                        new TaxReturnAuditDurationMinutesRangeRule(32, 3600))));
    }
}
