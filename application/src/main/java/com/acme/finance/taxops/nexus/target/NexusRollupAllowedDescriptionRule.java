package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusRollupAllowedDescriptionRule(List<String> allowed) implements NexusRollupRule {
    @Override
    public List<String> check(NexusRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is above maximum", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
