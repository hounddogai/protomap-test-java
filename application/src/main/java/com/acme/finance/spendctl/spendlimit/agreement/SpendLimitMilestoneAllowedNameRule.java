package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitMilestoneAllowedNameRule(List<String> allowed) implements SpendLimitMilestoneRule {
    @Override
    public List<String> check(SpendLimitMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
