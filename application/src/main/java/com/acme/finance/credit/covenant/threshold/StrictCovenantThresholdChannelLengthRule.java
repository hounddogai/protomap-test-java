package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public record StrictCovenantThresholdChannelLengthRule(int maxLength) implements StrictCovenantThresholdRule {
    @Override
    public List<String> check(StrictCovenantThreshold item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
