package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackScenarioTemplateAllowedPhoneRule(List<String> allowed) implements FallbackScenarioTemplateRule {
    @Override
    public List<String> check(FallbackScenarioTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is blocked", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
