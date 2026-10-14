package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public record ManualScenarioNoticeRequiredCodeRule(String message) implements ManualScenarioNoticeRule {
    @Override
    public List<String> check(ManualScenarioNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
