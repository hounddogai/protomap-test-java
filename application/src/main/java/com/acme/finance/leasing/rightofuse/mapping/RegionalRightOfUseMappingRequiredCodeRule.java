package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalRightOfUseMappingRequiredCodeRule(String message) implements RegionalRightOfUseMappingRule {
    @Override
    public List<String> check(RegionalRightOfUseMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
