package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundMappingRequiredCostCenterRule(String message) implements FundMappingRule {
    @Override
    public List<String> check(FundMapping item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
