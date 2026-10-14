package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record ValidationPreferenceCodeLengthRule(int maxLength) implements ValidationPreferenceRule {
    @Override
    public List<String> check(ValidationPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
