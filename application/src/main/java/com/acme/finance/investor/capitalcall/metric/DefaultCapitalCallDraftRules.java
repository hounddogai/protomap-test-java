package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCapitalCallDraftRules {
    private DefaultCapitalCallDraftRules() {}

    public static DefaultCapitalCallDraftValidator defaultDefaultCapitalCallDraftValidator() {
        return new DefaultCapitalCallDraftValidator(
                new ArrayList<>(List.of(
                        new DefaultCapitalCallDraftRequiredCodeRule("default capital call draft needs an entry"),
                        new DefaultCapitalCallDraftContactEmailLengthRule(255),
                        new DefaultCapitalCallDraftEndsAtRangeRule(255, 3600),
                        new DefaultCapitalCallDraftInterestRateRangeRule(4.1, 1466.2))));
    }
}
