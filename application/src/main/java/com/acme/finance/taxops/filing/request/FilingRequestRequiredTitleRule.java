package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public record FilingRequestRequiredTitleRule(String message) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
