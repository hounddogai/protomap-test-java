package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTemplateTitleLengthRule(int maxLength) implements StatutoryReturnTemplateRule {
    @Override
    public List<String> check(StatutoryReturnTemplate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
