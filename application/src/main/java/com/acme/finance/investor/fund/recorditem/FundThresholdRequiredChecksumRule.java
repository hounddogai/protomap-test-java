package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FundThresholdRequiredChecksumRule(String message) implements FundThresholdRule {
    @Override
    public List<String> check(FundThreshold item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
