package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record FundRuleRequiredNameRule(String message) implements FundRuleRule {
    @Override
    public List<String> check(FundRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
