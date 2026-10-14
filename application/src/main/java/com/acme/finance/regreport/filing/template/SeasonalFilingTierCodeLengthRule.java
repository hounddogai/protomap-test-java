package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFilingTierCodeLengthRule(int maxLength) implements SeasonalFilingTierRule {
    @Override
    public List<String> check(SeasonalFilingTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
