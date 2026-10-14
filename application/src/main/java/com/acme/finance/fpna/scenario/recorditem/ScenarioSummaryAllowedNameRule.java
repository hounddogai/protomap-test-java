package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioSummaryAllowedNameRule(List<String> allowed) implements ScenarioSummaryRule {
    @Override
    public List<String> check(ScenarioSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is blocked", item.getName())));
        }
        return new ArrayList<>();
    }
}
