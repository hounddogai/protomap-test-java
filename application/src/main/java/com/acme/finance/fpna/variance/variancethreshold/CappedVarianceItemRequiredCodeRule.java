package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record CappedVarianceItemRequiredCodeRule(String message) implements CappedVarianceItemRule {
    @Override
    public List<String> check(CappedVarianceItem item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
