package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record RegionalValidationTargetActiveGuardRule(int limit) implements RegionalValidationTargetRule {
    @Override
    public List<String> check(RegionalValidationTarget item) {
        if (item.isActive() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while active", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
