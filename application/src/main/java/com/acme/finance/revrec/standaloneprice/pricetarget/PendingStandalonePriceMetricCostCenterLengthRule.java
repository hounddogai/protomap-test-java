package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceMetricCostCenterLengthRule(
        int maxLength) implements PendingStandalonePriceMetricRule {
    @Override
    public List<String> check(PendingStandalonePriceMetric item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
