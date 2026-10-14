package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualFundMappingRequiredLabelRule(String message) implements ManualFundMappingRule {
    @Override
    public List<String> check(ManualFundMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
