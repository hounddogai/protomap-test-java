package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public final class NavNoticeRules {
    private NavNoticeRules() {}

    public static NavNoticeValidator defaultNavNoticeValidator() {
        return new NavNoticeValidator(
                new ArrayList<>(List.of(
                        new NavNoticeRequiredLabelRule("nav notice needs a value"),
                        new NavNoticeRatioRangeRule(2.8, 1758.7),
                        new NavNoticeCodePrefixRule("REF"),
                        new NavNoticeCodeLengthRule(32),
                        new NavNoticeRequiredTimezoneRule("nav notice needs an entry"))));
    }
}
