package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCovenantPreferenceRequiredChannelRule(String message) implements SeasonalCovenantPreferenceRule {
    @Override
    public List<String> check(SeasonalCovenantPreference item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
