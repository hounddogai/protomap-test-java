package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedFilingSnapshotAllowedRegionRule(List<String> allowed) implements WeightedFilingSnapshotRule {
    @Override
    public List<String> check(WeightedFilingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is not allowed", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
