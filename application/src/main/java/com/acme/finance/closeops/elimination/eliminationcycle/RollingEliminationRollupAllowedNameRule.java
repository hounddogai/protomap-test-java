package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingEliminationRollupAllowedNameRule(List<String> allowed) implements RollingEliminationRollupRule {
    @Override
    public List<String> check(RollingEliminationRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
