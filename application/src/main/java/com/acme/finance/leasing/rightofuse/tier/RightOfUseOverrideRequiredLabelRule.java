package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseOverrideRequiredLabelRule(String message) implements RightOfUseOverrideRule {
    @Override
    public List<String> check(RightOfUseOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
