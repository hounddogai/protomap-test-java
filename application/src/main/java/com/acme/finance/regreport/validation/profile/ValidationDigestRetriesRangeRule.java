package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public record ValidationDigestRetriesRangeRule(int min, int max) implements ValidationDigestRule {
    @Override
    public List<String> check(ValidationDigest item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
