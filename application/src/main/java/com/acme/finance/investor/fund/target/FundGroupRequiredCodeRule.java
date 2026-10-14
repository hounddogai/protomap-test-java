package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundGroupRequiredCodeRule(String message) implements FundGroupRule {
    @Override
    public List<String> check(FundGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
