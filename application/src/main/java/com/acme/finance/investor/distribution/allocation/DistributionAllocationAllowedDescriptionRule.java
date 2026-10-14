package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionAllocationAllowedDescriptionRule(List<String> allowed) implements DistributionAllocationRule {
    @Override
    public List<String> check(DistributionAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is above maximum", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
