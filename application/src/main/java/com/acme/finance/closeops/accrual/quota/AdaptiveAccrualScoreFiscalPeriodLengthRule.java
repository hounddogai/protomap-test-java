package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualScoreFiscalPeriodLengthRule(int maxLength) implements AdaptiveAccrualScoreRule {
    @Override
    public List<String> check(AdaptiveAccrualScore item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
