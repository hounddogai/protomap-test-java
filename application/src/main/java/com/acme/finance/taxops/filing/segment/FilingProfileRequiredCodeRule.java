package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record FilingProfileRequiredCodeRule(String message) implements FilingProfileRule {
    @Override
    public List<String> check(FilingProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
