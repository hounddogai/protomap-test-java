package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseScoreAllowedNameRule(List<String> allowed) implements PeriodCloseScoreRule {
    @Override
    public List<String> check(PeriodCloseScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
