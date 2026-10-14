package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackFundPreferenceRequiredDescriptionRule(String message) implements FallbackFundPreferenceRule {
    @Override
    public List<String> check(FallbackFundPreference item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
