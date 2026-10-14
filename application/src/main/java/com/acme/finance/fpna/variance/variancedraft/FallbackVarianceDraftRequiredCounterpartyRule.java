package com.acme.finance.fpna.variance.variancedraft;

import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceDraftRequiredCounterpartyRule(String message) implements FallbackVarianceDraftRule {
    @Override
    public List<String> check(FallbackVarianceDraft item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
