package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FilingAdjustmentRequiredCounterpartyRule(String message) implements FilingAdjustmentRule {
    @Override
    public List<String> check(FilingAdjustment item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
