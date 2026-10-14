package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundTargetRequiredLabelRule(String message) implements LegacyFundTargetRule {
    @Override
    public List<String> check(LegacyFundTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
