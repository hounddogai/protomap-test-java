package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public record RenewalRequestExternalRefLengthRule(int maxLength) implements RenewalRequestRule {
    @Override
    public List<String> check(RenewalRequest item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
