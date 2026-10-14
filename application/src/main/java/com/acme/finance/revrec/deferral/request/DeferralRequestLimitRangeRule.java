package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public record DeferralRequestLimitRangeRule(int min, int max) implements DeferralRequestRule {
    @Override
    public List<String> check(DeferralRequest item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
