package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseTierRequiredEntityCodeRule(String message) implements RightOfUseTierRule {
    @Override
    public List<String> check(RightOfUseTier item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
