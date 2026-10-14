package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record FundPreferenceRequiredLedgerCodeRule(String message) implements FundPreferenceRule {
    @Override
    public List<String> check(FundPreference item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
