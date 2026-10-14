package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseDigestRequiredCodeRule(String message) implements PeriodCloseDigestRule {
    @Override
    public List<String> check(PeriodCloseDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
