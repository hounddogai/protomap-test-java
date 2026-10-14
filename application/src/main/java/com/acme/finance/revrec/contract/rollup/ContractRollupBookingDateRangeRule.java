package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record ContractRollupBookingDateRangeRule(int min, int max) implements ContractRollupRule {
    @Override
    public List<String> check(ContractRollup item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
