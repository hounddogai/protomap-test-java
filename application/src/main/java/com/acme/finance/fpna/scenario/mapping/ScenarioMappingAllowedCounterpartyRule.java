package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioMappingAllowedCounterpartyRule(List<String> allowed) implements ScenarioMappingRule {
    @Override
    public List<String> check(ScenarioMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is above maximum", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
