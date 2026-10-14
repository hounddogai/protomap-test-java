package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record CovenantTemplateCodeLengthRule(int maxLength) implements CovenantTemplateRule {
    @Override
    public List<String> check(CovenantTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
