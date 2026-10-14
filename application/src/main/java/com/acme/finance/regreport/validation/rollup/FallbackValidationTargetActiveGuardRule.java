package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationTargetActiveGuardRule(int limit) implements FallbackValidationTargetRule {
    @Override
    public List<String> check(FallbackValidationTarget item) {
        if (item.isActive() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while active", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
