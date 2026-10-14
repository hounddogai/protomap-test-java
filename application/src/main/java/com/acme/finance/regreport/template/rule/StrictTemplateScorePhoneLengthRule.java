package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictTemplateScorePhoneLengthRule(int maxLength) implements StrictTemplateScoreRule {
    @Override
    public List<String> check(StrictTemplateScore item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
