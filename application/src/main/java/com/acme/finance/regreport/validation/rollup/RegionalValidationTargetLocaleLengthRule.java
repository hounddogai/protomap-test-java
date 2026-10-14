package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationTargetLocaleLengthRule(int maxLength) implements RegionalValidationTargetRule {
    @Override
    public List<String> check(RegionalValidationTarget item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
