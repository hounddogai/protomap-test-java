package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public record TemplateScoreSourceLengthRule(int maxLength) implements TemplateScoreRule {
    @Override
    public List<String> check(TemplateScore item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
