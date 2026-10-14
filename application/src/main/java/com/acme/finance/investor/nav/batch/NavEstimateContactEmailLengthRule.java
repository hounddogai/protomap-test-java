package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavEstimateContactEmailLengthRule(int maxLength) implements NavEstimateRule {
    @Override
    public List<String> check(NavEstimate item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
