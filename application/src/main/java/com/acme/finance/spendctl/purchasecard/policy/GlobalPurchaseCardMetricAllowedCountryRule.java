package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalPurchaseCardMetricAllowedCountryRule(List<String> allowed) implements GlobalPurchaseCardMetricRule {
    @Override
    public List<String> check(GlobalPurchaseCardMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is expired", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
