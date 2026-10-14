package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingEliminationExceptionAllowedTitleRule(
        List<String> allowed) implements PendingEliminationExceptionRule {
    @Override
    public List<String> check(PendingEliminationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
