package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record DefaultFundMappingCodeLengthRule(int maxLength) implements DefaultFundMappingRule {
    @Override
    public List<String> check(DefaultFundMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
