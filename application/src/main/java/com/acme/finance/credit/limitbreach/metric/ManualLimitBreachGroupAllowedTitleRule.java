package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachGroupAllowedTitleRule(List<String> allowed) implements ManualLimitBreachGroupRule {
    @Override
    public List<String> check(ManualLimitBreachGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
