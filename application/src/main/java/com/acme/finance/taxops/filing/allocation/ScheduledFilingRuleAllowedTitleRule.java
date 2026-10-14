package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingRuleAllowedTitleRule(List<String> allowed) implements ScheduledFilingRuleRule {
    @Override
    public List<String> check(ScheduledFilingRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
