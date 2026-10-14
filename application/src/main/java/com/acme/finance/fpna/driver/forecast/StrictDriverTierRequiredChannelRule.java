package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverTierRequiredChannelRule(String message) implements StrictDriverTierRule {
    @Override
    public List<String> check(StrictDriverTier item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
