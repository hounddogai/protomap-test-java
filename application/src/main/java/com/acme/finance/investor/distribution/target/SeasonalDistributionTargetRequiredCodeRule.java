package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDistributionTargetRequiredCodeRule(String message) implements SeasonalDistributionTargetRule {
    @Override
    public List<String> check(SeasonalDistributionTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
