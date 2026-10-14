package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingBundleActiveGuardRule(double limit) implements SeasonalWithholdingBundleRule {
    @Override
    public List<String> check(SeasonalWithholdingBundle item) {
        if (item.isActive() && item.getMaximum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("maximum %s exceeds %s while active", item.getMaximum(), limit)));
        }
        return new ArrayList<>();
    }
}
