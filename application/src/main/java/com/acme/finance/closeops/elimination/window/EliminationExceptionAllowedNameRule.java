package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationExceptionAllowedNameRule(List<String> allowed) implements EliminationExceptionRule {
    @Override
    public List<String> check(EliminationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
