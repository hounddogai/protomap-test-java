package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionClaimRequiredCodeRule(String message) implements DistributionClaimRule {
    @Override
    public List<String> check(DistributionClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
