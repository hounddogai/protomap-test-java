package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioMilestoneCodeLengthRule(int maxLength) implements CappedScenarioMilestoneRule {
    @Override
    public List<String> check(CappedScenarioMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
