package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionTargetCounterpartyLengthRule(int maxLength) implements PrimaryDistributionTargetRule {
    @Override
    public List<String> check(PrimaryDistributionTarget item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
