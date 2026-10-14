package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class FilingQuotaRules {
    private FilingQuotaRules() {}

    public static FilingQuotaValidator defaultFilingQuotaValidator() {
        return new FilingQuotaValidator(
                new ArrayList<>(List.of(
                        new FilingQuotaCodeLengthRule(120),
                        new FilingQuotaCodePrefixRule("REF"),
                        new FilingQuotaRequiredCodeRule("filing quota needs a value"),
                        new FilingQuotaBudgetRangeRule(0.3, 875.2),
                        new FilingQuotaAllowedCodeRule(new ArrayList<>()))));
    }
}
