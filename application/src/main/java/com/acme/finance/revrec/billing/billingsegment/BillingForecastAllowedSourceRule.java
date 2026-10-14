package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingForecastAllowedSourceRule(List<String> allowed) implements BillingForecastRule {
    @Override
    public List<String> check(BillingForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is missing", item.getSource())));
        }
        return new ArrayList<>();
    }
}
