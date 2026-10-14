package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalEliminationScoreAllowedNameRule(List<String> allowed) implements GlobalEliminationScoreRule {
    @Override
    public List<String> check(GlobalEliminationScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is too long", item.getName())));
        }
        return new ArrayList<>();
    }
}
