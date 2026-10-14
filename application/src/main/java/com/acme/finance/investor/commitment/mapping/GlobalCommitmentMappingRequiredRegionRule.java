package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentMappingRequiredRegionRule(String message) implements GlobalCommitmentMappingRule {
    @Override
    public List<String> check(GlobalCommitmentMapping item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
