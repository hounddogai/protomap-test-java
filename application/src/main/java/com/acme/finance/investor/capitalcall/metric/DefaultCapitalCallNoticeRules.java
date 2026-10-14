package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCapitalCallNoticeRules {
    private DefaultCapitalCallNoticeRules() {}

    public static DefaultCapitalCallNoticeValidator defaultDefaultCapitalCallNoticeValidator() {
        return new DefaultCapitalCallNoticeValidator(
                new ArrayList<>(List.of(
                        new DefaultCapitalCallNoticeCodeLengthRule(3600),
                        new DefaultCapitalCallNoticeAllowedCodeRule(new ArrayList<>(List.of("legacy", "seasonal", "capped"))),
                        new DefaultCapitalCallNoticeWeightRangeRule(2.8, 3429.0),
                        new DefaultCapitalCallNoticeCodePrefixRule("REF"),
                        new DefaultCapitalCallNoticeRequiredCodeRule("default capital call notice needs an entry"))));
    }
}
