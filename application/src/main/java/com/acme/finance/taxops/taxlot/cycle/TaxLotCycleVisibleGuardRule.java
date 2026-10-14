package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotCycleVisibleGuardRule(double limit) implements TaxLotCycleRule {
    @Override
    public List<String> check(TaxLotCycle item) {
        if (item.isVisible() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while visible", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
