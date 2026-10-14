package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleForecastAllowedNameRule(List<String> allowed) implements PaymentScheduleForecastRule {
    @Override
    public List<String> check(PaymentScheduleForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
