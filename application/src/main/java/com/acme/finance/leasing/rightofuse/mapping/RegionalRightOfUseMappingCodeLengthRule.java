package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalRightOfUseMappingCodeLengthRule(int maxLength) implements RegionalRightOfUseMappingRule {
    @Override
    public List<String> check(RegionalRightOfUseMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
