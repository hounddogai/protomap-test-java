package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusTemplateAllowedExternalRefRule(List<String> allowed) implements NexusTemplateRule {
    @Override
    public List<String> check(NexusTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is too long", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
