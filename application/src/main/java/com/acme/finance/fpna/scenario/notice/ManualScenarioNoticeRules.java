package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public final class ManualScenarioNoticeRules {
    private ManualScenarioNoticeRules() {}

    public static ManualScenarioNoticeValidator defaultManualScenarioNoticeValidator() {
        return new ManualScenarioNoticeValidator(
                new ArrayList<>(List.of(
                        new ManualScenarioNoticeRequiredCodeRule("manual scenario notice needs this field"),
                        new ManualScenarioNoticeCodePrefixRule("OPS"),
                        new ManualScenarioNoticeExpiresAtRangeRule(120, 86400),
                        new ManualScenarioNoticeCreatedAtRangeRule(16, 1000))));
    }
}
