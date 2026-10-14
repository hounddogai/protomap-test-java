package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackSweepOverrideRequiredCodeRule(String message) implements FallbackSweepOverrideRule {
    @Override
    public List<String> check(FallbackSweepOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
