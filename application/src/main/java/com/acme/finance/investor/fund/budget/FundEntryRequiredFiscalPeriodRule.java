package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public record FundEntryRequiredFiscalPeriodRule(String message) implements FundEntryRule {
    @Override
    public List<String> check(FundEntry item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
