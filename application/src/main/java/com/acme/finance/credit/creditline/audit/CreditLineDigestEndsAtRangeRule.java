package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineDigestEndsAtRangeRule(int min, int max) implements CreditLineDigestRule {
    @Override
    public List<String> check(CreditLineDigest item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
