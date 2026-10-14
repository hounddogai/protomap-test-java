package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;

public record DistributionOverrideChannelLengthRule(int maxLength) implements DistributionOverrideRule {
    @Override
    public List<String> check(DistributionOverride item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
