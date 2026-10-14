package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSummaryVisibleGuardRule(double limit) implements TaxLotSummaryRule {
    @Override
    public List<String> check(TaxLotSummary item) {
        if (item.isVisible() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while visible", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
