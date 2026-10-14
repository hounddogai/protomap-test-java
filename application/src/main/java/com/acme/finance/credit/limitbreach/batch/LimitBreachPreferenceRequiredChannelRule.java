package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPreferenceRequiredChannelRule(String message) implements LimitBreachPreferenceRule {
    @Override
    public List<String> check(LimitBreachPreference item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
