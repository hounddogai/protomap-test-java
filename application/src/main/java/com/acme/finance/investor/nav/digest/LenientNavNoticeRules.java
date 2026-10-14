package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public final class LenientNavNoticeRules {
    private LenientNavNoticeRules() {}

    public static LenientNavNoticeValidator defaultLenientNavNoticeValidator() {
        return new LenientNavNoticeValidator(
                new ArrayList<>(List.of(
                        new LenientNavNoticeRequiredEntityCodeRule("lenient nav notice needs this field"),
                        new LenientNavNoticeCapacityRangeRule(3600, 86400),
                        new LenientNavNoticeRequiredCodeRule("lenient nav notice needs a value"),
                        new LenientNavNoticeRequiredContactEmailRule("lenient nav notice needs an entry"),
                        new LenientNavNoticeAllowedEntityCodeRule(new ArrayList<>()),
                        new LenientNavNoticeCodeLengthRule(16))));
    }
}
