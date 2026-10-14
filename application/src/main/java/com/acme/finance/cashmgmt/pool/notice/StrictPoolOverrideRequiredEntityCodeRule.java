package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record StrictPoolOverrideRequiredEntityCodeRule(String message) implements StrictPoolOverrideRule {
    @Override
    public List<String> check(StrictPoolOverride item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
