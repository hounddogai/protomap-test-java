package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallMappingCodeLengthRule(int maxLength) implements GlobalCapitalCallMappingRule {
    @Override
    public List<String> check(GlobalCapitalCallMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
