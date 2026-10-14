package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingRenewalMilestoneAllowedEntityCodeRule(
        List<String> allowed) implements RollingRenewalMilestoneRule {
    @Override
    public List<String> check(RollingRenewalMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is missing", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
