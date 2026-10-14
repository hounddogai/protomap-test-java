package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionBundleAllowedNameRule(List<String> allowed) implements DistributionBundleRule {
    @Override
    public List<String> check(DistributionBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
