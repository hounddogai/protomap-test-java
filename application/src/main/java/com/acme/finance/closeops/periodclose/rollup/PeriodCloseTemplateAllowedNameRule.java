package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseTemplateAllowedNameRule(List<String> allowed) implements PeriodCloseTemplateRule {
    @Override
    public List<String> check(PeriodCloseTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is blocked", item.getName())));
        }
        return new ArrayList<>();
    }
}
