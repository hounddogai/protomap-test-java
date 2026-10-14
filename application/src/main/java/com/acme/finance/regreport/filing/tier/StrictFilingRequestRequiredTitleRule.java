package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingRequestRequiredTitleRule(String message) implements StrictFilingRequestRule {
    @Override
    public List<String> check(StrictFilingRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
