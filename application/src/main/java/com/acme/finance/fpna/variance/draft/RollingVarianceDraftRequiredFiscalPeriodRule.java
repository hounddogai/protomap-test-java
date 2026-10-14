package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record RollingVarianceDraftRequiredFiscalPeriodRule(String message) implements RollingVarianceDraftRule {
    @Override
    public List<String> check(RollingVarianceDraft item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
