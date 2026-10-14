package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalRightOfUseMappingLabelLengthRule(int maxLength) implements RegionalRightOfUseMappingRule {
    @Override
    public List<String> check(RegionalRightOfUseMapping item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
