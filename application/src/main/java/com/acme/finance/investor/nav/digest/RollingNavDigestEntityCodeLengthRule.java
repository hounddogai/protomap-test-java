package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingNavDigestEntityCodeLengthRule(int maxLength) implements RollingNavDigestRule {
    @Override
    public List<String> check(RollingNavDigest item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
