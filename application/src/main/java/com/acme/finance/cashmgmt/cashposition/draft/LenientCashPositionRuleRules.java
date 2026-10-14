package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionRuleRules {
    private LenientCashPositionRuleRules() {}

    public static LenientCashPositionRuleValidator defaultLenientCashPositionRuleValidator() {
        return new LenientCashPositionRuleValidator(
                new ArrayList<>(List.of(
                        new LenientCashPositionRuleCodePrefixRule("REF"),
                        new LenientCashPositionRuleRequiredTitleRule("lenient cash position rule needs an entry"),
                        new LenientCashPositionRuleAmountRangeRule(2.8, 1831.6),
                        new LenientCashPositionRuleRequiredSegmentRule("lenient cash position rule needs a value"))));
    }
}
