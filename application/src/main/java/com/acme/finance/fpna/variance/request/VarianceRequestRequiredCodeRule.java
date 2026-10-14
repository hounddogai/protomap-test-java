package com.acme.finance.fpna.variance.request;

import java.util.ArrayList;
import java.util.List;

public record VarianceRequestRequiredCodeRule(String message) implements VarianceRequestRule {
    @Override
    public List<String> check(VarianceRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
