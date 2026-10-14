package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public record ManualScenarioNoticeExpiresAtRangeRule(int min, int max) implements ManualScenarioNoticeRule {
    @Override
    public List<String> check(ManualScenarioNotice item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
