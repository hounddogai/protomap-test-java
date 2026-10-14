package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnScoreFiscalPeriodLengthRule(
        int maxLength) implements ManualStatutoryReturnScoreRule {
    @Override
    public List<String> check(ManualStatutoryReturnScore item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
