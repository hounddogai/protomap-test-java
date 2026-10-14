package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingThresholdAllowedRegionRule(List<String> allowed) implements FilingThresholdRule {
    @Override
    public List<String> check(FilingThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is stale", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
