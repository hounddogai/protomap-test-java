package com.acme.finance.investor.capitalcall.policy;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallRequestRequiredCodeRule(String message) implements CapitalCallRequestRule {
    @Override
    public List<String> check(CapitalCallRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
