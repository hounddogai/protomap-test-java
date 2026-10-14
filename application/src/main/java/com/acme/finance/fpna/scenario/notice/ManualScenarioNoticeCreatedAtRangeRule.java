package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public record ManualScenarioNoticeCreatedAtRangeRule(int min, int max) implements ManualScenarioNoticeRule {
    @Override
    public List<String> check(ManualScenarioNotice item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
