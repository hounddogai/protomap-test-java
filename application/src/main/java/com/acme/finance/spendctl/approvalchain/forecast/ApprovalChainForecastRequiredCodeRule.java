package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainForecastRequiredCodeRule(String message) implements ApprovalChainForecastRule {
    @Override
    public List<String> check(ApprovalChainForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
