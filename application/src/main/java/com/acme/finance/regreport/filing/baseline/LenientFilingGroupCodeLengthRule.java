package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingGroupCodeLengthRule(int maxLength) implements LenientFilingGroupRule {
    @Override
    public List<String> check(LenientFilingGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
