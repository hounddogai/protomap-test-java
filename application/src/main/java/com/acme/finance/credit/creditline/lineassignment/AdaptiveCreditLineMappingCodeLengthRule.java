package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineMappingCodeLengthRule(int maxLength) implements AdaptiveCreditLineMappingRule {
    @Override
    public List<String> check(AdaptiveCreditLineMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
