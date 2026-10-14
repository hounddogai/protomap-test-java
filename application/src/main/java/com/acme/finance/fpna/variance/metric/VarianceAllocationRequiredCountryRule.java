package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceAllocationRequiredCountryRule(String message) implements VarianceAllocationRule {
    @Override
    public List<String> check(VarianceAllocation item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
