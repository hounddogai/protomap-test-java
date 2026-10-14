package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceMetricAllowedUnitRule(
        List<String> allowed) implements PendingStandalonePriceMetricRule {
    @Override
    public List<String> check(PendingStandalonePriceMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is too long", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
