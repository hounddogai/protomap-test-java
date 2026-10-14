package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavEntryFiscalPeriodLengthRule(int maxLength) implements WeightedNavEntryRule {
    @Override
    public List<String> check(WeightedNavEntry item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
