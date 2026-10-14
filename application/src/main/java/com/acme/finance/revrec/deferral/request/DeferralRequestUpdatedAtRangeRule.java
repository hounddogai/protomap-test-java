package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public record DeferralRequestUpdatedAtRangeRule(int min, int max) implements DeferralRequestRule {
    @Override
    public List<String> check(DeferralRequest item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
