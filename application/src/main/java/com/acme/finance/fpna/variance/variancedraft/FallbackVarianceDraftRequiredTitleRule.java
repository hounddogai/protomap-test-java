package com.acme.finance.fpna.variance.variancedraft;

import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceDraftRequiredTitleRule(String message) implements FallbackVarianceDraftRule {
    @Override
    public List<String> check(FallbackVarianceDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
