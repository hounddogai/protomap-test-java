package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationMilestoneAllowedCodeRule(List<String> allowed) implements AllocationMilestoneRule {
    @Override
    public List<String> check(AllocationMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
