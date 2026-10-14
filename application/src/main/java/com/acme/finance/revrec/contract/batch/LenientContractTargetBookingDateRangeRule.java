package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientContractTargetBookingDateRangeRule(int min, int max) implements LenientContractTargetRule {
    @Override
    public List<String> check(LenientContractTarget item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
