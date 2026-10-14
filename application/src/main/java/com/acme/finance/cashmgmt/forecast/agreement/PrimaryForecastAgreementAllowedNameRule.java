package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastAgreementAllowedNameRule(List<String> allowed) implements PrimaryForecastAgreementRule {
    @Override
    public List<String> check(PrimaryForecastAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
