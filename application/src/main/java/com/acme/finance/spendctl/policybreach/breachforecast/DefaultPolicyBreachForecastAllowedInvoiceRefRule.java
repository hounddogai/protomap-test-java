package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultPolicyBreachForecastAllowedInvoiceRefRule(
        List<String> allowed) implements DefaultPolicyBreachForecastRule {
    @Override
    public List<String> check(DefaultPolicyBreachForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is below minimum", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
