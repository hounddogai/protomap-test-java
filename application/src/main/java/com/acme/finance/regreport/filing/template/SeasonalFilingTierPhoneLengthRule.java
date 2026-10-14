package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingTierPhoneLengthRule(int maxLength) implements SeasonalFilingTierRule {
    @Override
    public List<String> check(SeasonalFilingTier item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
