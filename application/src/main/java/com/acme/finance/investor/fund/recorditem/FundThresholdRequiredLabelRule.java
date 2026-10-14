package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FundThresholdRequiredLabelRule(String message) implements FundThresholdRule {
    @Override
    public List<String> check(FundThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
