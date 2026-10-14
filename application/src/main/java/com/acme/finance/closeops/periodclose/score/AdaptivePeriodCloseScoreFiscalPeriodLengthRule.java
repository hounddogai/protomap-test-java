package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseScoreFiscalPeriodLengthRule(int maxLength) implements AdaptivePeriodCloseScoreRule {
    @Override
    public List<String> check(AdaptivePeriodCloseScore item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
