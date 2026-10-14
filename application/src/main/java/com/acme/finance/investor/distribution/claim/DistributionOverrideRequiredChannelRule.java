package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionOverrideRequiredChannelRule(String message) implements DistributionOverrideRule {
    @Override
    public List<String> check(DistributionOverride item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
