package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioMilestoneExternalRefLengthRule(int maxLength) implements CappedScenarioMilestoneRule {
    @Override
    public List<String> check(CappedScenarioMilestone item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
