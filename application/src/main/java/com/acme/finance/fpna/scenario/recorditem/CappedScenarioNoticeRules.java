package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CappedScenarioNoticeRules {
    private CappedScenarioNoticeRules() {}

    public static CappedScenarioNoticeValidator defaultCappedScenarioNoticeValidator() {
        return new CappedScenarioNoticeValidator(
                new ArrayList<>(List.of(
                        new CappedScenarioNoticeLimitRangeRule(16, 64),
                        new CappedScenarioNoticeCodeLengthRule(86400),
                        new CappedScenarioNoticeRequiredCategoryRule("capped scenario notice needs a value"),
                        new CappedScenarioNoticeCodePrefixRule("ACM"))));
    }
}
