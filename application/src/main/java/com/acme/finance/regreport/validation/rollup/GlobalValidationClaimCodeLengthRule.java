package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationClaimCodeLengthRule(int maxLength) implements GlobalValidationClaimRule {
    @Override
    public List<String> check(GlobalValidationClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
