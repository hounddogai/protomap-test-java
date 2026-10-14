package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public final class FilingSummaryRules {
    private FilingSummaryRules() {}

    public static FilingSummaryValidator defaultFilingSummaryValidator() {
        return new FilingSummaryValidator(
                new ArrayList<>(List.of(
                        new FilingSummaryRequiredNameRule("filing summary needs this field"),
                        new FilingSummaryRequiredCurrencyRule("filing summary needs an entry"),
                        new FilingSummaryCodePrefixRule("REF"),
                        new FilingSummaryCodeLengthRule(1000))));
    }
}
