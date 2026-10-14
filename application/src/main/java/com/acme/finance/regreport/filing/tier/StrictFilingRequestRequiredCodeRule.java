package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingRequestRequiredCodeRule(String message) implements StrictFilingRequestRule {
    @Override
    public List<String> check(StrictFilingRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
