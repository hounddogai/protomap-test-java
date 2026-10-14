package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientValidationAdjustmentCodePrefixRule(String prefix) implements LenientValidationAdjustmentRule {
    @Override
    public List<String> check(LenientValidationAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
