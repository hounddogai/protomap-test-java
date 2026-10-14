package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCreditLineWindowRules {
    private PrimaryCreditLineWindowRules() {}

    public static PrimaryCreditLineWindowValidator defaultPrimaryCreditLineWindowValidator() {
        return new PrimaryCreditLineWindowValidator(
                new ArrayList<>(List.of(
                        new PrimaryCreditLineWindowNameLengthRule(86400),
                        new PrimaryCreditLineWindowRequiredNameRule("primary credit line window needs an entry"),
                        new PrimaryCreditLineWindowExpiresAtRangeRule(3600, 3600),
                        new PrimaryCreditLineWindowRequiredChecksumRule("primary credit line window needs a value"),
                        new PrimaryCreditLineWindowChecksumLengthRule(86400))));
    }
}
