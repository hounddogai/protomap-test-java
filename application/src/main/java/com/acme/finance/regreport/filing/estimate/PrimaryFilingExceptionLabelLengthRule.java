package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingExceptionLabelLengthRule(int maxLength) implements PrimaryFilingExceptionRule {
    @Override
    public List<String> check(PrimaryFilingException item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
