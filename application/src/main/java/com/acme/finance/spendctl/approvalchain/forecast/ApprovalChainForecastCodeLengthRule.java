package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;

public record ApprovalChainForecastCodeLengthRule(int maxLength) implements ApprovalChainForecastRule {
    @Override
    public List<String> check(ApprovalChainForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
