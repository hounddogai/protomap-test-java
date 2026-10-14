package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationTargetRequiredCodeRule(String message) implements FallbackValidationTargetRule {
    @Override
    public List<String> check(FallbackValidationTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
