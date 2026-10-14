package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationClaimCodeLengthRule(int maxLength) implements ScheduledValidationClaimRule {
    @Override
    public List<String> check(ScheduledValidationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
