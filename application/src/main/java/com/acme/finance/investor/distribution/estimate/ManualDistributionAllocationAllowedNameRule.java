package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualDistributionAllocationAllowedNameRule(
        List<String> allowed) implements ManualDistributionAllocationRule {
    @Override
    public List<String> check(ManualDistributionAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
