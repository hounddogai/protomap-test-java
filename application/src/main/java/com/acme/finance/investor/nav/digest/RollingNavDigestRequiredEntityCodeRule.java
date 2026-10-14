package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingNavDigestRequiredEntityCodeRule(String message) implements RollingNavDigestRule {
    @Override
    public List<String> check(RollingNavDigest item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
