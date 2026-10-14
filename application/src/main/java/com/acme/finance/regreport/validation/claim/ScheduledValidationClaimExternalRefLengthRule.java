package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationClaimExternalRefLengthRule(int maxLength) implements ScheduledValidationClaimRule {
    @Override
    public List<String> check(ScheduledValidationClaim item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
