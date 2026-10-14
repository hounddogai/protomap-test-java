package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionMappingAllowedReviewerRule(List<String> allowed) implements DistributionMappingRule {
    @Override
    public List<String> check(DistributionMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is inconsistent", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
