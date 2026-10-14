package com.acme.finance.leasing.renewal.review;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRenewalProfileCodeLengthRule(int maxLength) implements AdaptiveRenewalProfileRule {
    @Override
    public List<String> check(AdaptiveRenewalProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
