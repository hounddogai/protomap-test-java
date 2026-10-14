package com.acme.finance.fpna.variance.variancedraft;

import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceDraftCounterpartyLengthRule(int maxLength) implements FallbackVarianceDraftRule {
    @Override
    public List<String> check(FallbackVarianceDraft item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
