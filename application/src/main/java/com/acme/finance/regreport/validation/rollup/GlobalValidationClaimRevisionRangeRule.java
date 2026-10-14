package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationClaimRevisionRangeRule(int min, int max) implements GlobalValidationClaimRule {
    @Override
    public List<String> check(GlobalValidationClaim item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
