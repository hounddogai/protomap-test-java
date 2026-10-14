package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public record CashPositionDigestSummaryLengthRule(int maxLength) implements CashPositionDigestRule {
    @Override
    public List<String> check(CashPositionDigest item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
