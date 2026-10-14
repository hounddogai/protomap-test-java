package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationClaimVersionRangeRule(int min, int max) implements ValidationClaimRule {
    @Override
    public List<String> check(ValidationClaim item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
