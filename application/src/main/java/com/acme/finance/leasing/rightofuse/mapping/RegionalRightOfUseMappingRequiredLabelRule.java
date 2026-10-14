package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalRightOfUseMappingRequiredLabelRule(String message) implements RegionalRightOfUseMappingRule {
    @Override
    public List<String> check(RegionalRightOfUseMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
