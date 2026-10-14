package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record CappedStatutoryReturnVarianceRequiredExternalRefRule(
        String message) implements CappedStatutoryReturnVarianceRule {
    @Override
    public List<String> check(CappedStatutoryReturnVariance item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
