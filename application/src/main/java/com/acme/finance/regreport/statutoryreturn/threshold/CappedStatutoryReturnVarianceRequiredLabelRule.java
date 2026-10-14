package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record CappedStatutoryReturnVarianceRequiredLabelRule(
        String message) implements CappedStatutoryReturnVarianceRule {
    @Override
    public List<String> check(CappedStatutoryReturnVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
