package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyScenarioRequestAllowedLocaleRule(List<String> allowed) implements LegacyScenarioRequestRule {
    @Override
    public List<String> check(LegacyScenarioRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is stale", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
