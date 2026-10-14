package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotMappingActiveGuardRule(double limit) implements DefaultTaxLotMappingRule {
    @Override
    public List<String> check(DefaultTaxLotMapping item) {
        if (item.isActive() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while active", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
