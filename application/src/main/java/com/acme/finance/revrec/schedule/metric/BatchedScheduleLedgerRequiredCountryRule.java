package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record BatchedScheduleLedgerRequiredCountryRule(String message) implements BatchedScheduleLedgerRule {
    @Override
    public List<String> check(BatchedScheduleLedger item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
