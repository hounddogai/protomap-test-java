package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMetricAllowedExternalRefRule(List<String> allowed) implements PurchaseCardMetricRule {
    @Override
    public List<String> check(PurchaseCardMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is blocked", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
