package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationVarianceAllowedNameRule(
        List<String> allowed) implements BatchedEliminationVarianceRule {
    @Override
    public List<String> check(BatchedEliminationVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
