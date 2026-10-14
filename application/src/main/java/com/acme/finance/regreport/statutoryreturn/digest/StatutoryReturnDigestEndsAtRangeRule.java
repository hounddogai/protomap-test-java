package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDigestEndsAtRangeRule(int min, int max) implements StatutoryReturnDigestRule {
    @Override
    public List<String> check(StatutoryReturnDigest item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
