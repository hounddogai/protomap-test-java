package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedScenarioMilestoneAllowedTitleRule(List<String> allowed) implements CappedScenarioMilestoneRule {
    @Override
    public List<String> check(CappedScenarioMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
