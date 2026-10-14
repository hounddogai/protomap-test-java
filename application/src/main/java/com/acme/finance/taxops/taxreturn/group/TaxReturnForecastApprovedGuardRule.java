package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnForecastApprovedGuardRule(double limit) implements TaxReturnForecastRule {
    @Override
    public List<String> check(TaxReturnForecast item) {
        if (item.isApproved() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while approved", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
