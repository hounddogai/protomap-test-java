package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeaseScoreAllowedRegionRule(List<String> allowed) implements LeaseScoreRule {
    @Override
    public List<String> check(LeaseScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is out of range", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
