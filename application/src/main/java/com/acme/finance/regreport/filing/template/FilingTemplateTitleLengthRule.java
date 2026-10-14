package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record FilingTemplateTitleLengthRule(int maxLength) implements FilingTemplateRule {
    @Override
    public List<String> check(FilingTemplate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
