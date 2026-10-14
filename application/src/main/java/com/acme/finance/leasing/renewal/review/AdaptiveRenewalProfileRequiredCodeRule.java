package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRenewalProfileRequiredCodeRule(String message) implements AdaptiveRenewalProfileRule {
    @Override
    public List<String> check(AdaptiveRenewalProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
