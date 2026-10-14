package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceProfileCounterpartyLengthRule(int maxLength) implements LegacyVarianceProfileRule {
    @Override
    public List<String> check(LegacyVarianceProfile item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
