package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record StrictPoolOverrideRequiredCodeRule(String message) implements StrictPoolOverrideRule {
    @Override
    public List<String> check(StrictPoolOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
