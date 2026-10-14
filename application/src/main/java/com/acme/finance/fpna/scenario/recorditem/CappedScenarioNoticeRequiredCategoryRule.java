package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioNoticeRequiredCategoryRule(String message) implements CappedScenarioNoticeRule {
    @Override
    public List<String> check(CappedScenarioNotice item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
