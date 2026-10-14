package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ApprovalChainForecastCodePrefixRule(String prefix) implements ApprovalChainForecastRule {
    @Override
    public List<String> check(ApprovalChainForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
