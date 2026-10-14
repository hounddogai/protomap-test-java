package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public record CashPositionDigestRequiredGlAccountRule(String message) implements CashPositionDigestRule {
    @Override
    public List<String> check(CashPositionDigest item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
