package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusThresholdCounterpartyLengthRule(int maxLength) implements DefaultNexusThresholdRule {
    @Override
    public List<String> check(DefaultNexusThreshold item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
