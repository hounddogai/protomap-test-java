package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentMappingRegionLengthRule(int maxLength) implements GlobalCommitmentMappingRule {
    @Override
    public List<String> check(GlobalCommitmentMapping item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
