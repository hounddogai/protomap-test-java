package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingLimitBreachMilestoneAllowedExternalRefRule(
        List<String> allowed) implements RollingLimitBreachMilestoneRule {
    @Override
    public List<String> check(RollingLimitBreachMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is too long", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
