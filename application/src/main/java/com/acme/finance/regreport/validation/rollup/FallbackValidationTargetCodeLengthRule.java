package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationTargetCodeLengthRule(int maxLength) implements FallbackValidationTargetRule {
    @Override
    public List<String> check(FallbackValidationTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
