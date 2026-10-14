package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMetricAllowedInvoiceRefRule(
        List<String> allowed) implements WeightedPolicyBreachMetricRule {
    @Override
    public List<String> check(WeightedPolicyBreachMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is out of range", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
