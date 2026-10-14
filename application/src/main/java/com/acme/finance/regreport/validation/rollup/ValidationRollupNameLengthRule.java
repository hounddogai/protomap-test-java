package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record ValidationRollupNameLengthRule(int maxLength) implements ValidationRollupRule {
    @Override
    public List<String> check(ValidationRollup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
