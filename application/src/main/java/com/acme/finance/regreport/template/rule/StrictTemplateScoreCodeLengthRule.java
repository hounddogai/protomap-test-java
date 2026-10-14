package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictTemplateScoreCodeLengthRule(int maxLength) implements StrictTemplateScoreRule {
    @Override
    public List<String> check(StrictTemplateScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
