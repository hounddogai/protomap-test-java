package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseOverrideRequiredEntityCodeRule(String message) implements PrimaryRightOfUseOverrideRule {
    @Override
    public List<String> check(PrimaryRightOfUseOverride item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
