package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationBundleAllowedSourceRule(List<String> allowed) implements SeasonalAllocationBundleRule {
    @Override
    public List<String> check(SeasonalAllocationBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is out of range", item.getSource())));
        }
        return new ArrayList<>();
    }
}
