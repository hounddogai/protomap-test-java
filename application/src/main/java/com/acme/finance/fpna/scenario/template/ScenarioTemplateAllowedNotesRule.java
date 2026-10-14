package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioTemplateAllowedNotesRule(List<String> allowed) implements ScenarioTemplateRule {
    @Override
    public List<String> check(ScenarioTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is below minimum", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
