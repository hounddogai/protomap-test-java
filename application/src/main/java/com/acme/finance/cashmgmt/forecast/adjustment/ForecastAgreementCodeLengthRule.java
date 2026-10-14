package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ForecastAgreementCodeLengthRule(int maxLength) implements ForecastAgreementRule {
    @Override
    public List<String> check(ForecastAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
