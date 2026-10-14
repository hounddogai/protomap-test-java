package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FundScheduleRequiredCostCenterRule(String message) implements FundScheduleRule {
    @Override
    public List<String> check(FundSchedule item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
