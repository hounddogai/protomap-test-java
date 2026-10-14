package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationTargetNameLengthRule(int maxLength) implements FallbackValidationTargetRule {
    @Override
    public List<String> check(FallbackValidationTarget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
