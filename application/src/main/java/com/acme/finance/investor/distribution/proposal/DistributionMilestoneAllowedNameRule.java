package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionMilestoneAllowedNameRule(List<String> allowed) implements DistributionMilestoneRule {
    @Override
    public List<String> check(DistributionMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
