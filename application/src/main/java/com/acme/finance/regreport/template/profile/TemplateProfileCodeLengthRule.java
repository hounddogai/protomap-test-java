package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record TemplateProfileCodeLengthRule(int maxLength) implements TemplateProfileRule {
    @Override
    public List<String> check(TemplateProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
