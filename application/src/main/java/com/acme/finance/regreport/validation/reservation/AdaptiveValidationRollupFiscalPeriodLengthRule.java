package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveValidationRollupFiscalPeriodLengthRule(int maxLength) implements AdaptiveValidationRollupRule {
    @Override
    public List<String> check(AdaptiveValidationRollup item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
