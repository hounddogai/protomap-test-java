package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverOverrideRequiredEntityCodeRule(String message) implements CappedDriverOverrideRule {
    @Override
    public List<String> check(CappedDriverOverride item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
