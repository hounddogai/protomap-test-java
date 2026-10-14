package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record FundRequestRequiredCodeRule(String message) implements FundRequestRule {
    @Override
    public List<String> check(FundRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
