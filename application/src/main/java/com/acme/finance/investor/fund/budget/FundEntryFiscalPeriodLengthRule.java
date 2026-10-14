package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundEntryFiscalPeriodLengthRule(int maxLength) implements FundEntryRule {
    @Override
    public List<String> check(FundEntry item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
