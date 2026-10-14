package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingSnapshotRegionLengthRule(int maxLength) implements WeightedFilingSnapshotRule {
    @Override
    public List<String> check(WeightedFilingSnapshot item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
