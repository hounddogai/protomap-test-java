package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record DistributionWindowCounterpartyLengthRule(int maxLength) implements DistributionWindowRule {
    @Override
    public List<String> check(DistributionWindow item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
