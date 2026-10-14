package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualFundMappingRegionLengthRule(int maxLength) implements ManualFundMappingRule {
    @Override
    public List<String> check(ManualFundMapping item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
