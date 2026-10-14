package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingTierNameLengthRule(int maxLength) implements ManualFilingTierRule {
    @Override
    public List<String> check(ManualFilingTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
