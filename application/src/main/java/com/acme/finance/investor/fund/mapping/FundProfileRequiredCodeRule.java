package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record FundProfileRequiredCodeRule(String message) implements FundProfileRule {
    @Override
    public List<String> check(FundProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
