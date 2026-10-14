package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public record FilingGroupCodeLengthRule(int maxLength) implements FilingGroupRule {
    @Override
    public List<String> check(FilingGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
