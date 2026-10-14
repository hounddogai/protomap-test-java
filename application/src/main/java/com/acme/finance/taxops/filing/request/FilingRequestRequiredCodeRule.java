package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;

public record FilingRequestRequiredCodeRule(String message) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
