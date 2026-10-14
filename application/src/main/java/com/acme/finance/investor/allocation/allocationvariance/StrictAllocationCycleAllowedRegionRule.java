package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictAllocationCycleAllowedRegionRule(List<String> allowed) implements StrictAllocationCycleRule {
    @Override
    public List<String> check(StrictAllocationCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is too long", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
