package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record RenewalRequestRequiredCodeRule(String message) implements RenewalRequestRule {
    @Override
    public List<String> check(RenewalRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
