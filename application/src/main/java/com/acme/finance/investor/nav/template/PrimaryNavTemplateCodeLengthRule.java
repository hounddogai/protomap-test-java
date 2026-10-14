package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record PrimaryNavTemplateCodeLengthRule(int maxLength) implements PrimaryNavTemplateRule {
    @Override
    public List<String> check(PrimaryNavTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
