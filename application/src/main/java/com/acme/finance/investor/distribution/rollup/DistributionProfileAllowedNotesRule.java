package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DistributionProfileAllowedNotesRule(List<String> allowed) implements DistributionProfileRule {
    @Override
    public List<String> check(DistributionProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is stale", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
