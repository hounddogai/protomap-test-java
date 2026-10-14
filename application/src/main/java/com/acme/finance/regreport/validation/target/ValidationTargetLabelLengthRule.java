package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public record ValidationTargetLabelLengthRule(int maxLength) implements ValidationTargetRule {
    @Override
    public List<String> check(ValidationTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
