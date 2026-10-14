package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictCovenantPlanAllowedOwnerIdRule(List<String> allowed) implements StrictCovenantPlanRule {
    @Override
    public List<String> check(StrictCovenantPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is out of range", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
