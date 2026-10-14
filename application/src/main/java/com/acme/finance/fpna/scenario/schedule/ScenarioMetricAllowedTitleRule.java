package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioMetricAllowedTitleRule(List<String> allowed) implements ScenarioMetricRule {
    @Override
    public List<String> check(ScenarioMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
