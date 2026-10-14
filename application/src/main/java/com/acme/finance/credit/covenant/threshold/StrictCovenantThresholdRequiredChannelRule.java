package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public record StrictCovenantThresholdRequiredChannelRule(String message) implements StrictCovenantThresholdRule {
    @Override
    public List<String> check(StrictCovenantThreshold item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
