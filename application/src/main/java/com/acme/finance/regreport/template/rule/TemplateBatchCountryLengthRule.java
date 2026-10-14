package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record TemplateBatchCountryLengthRule(int maxLength) implements TemplateBatchRule {
    @Override
    public List<String> check(TemplateBatch item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
