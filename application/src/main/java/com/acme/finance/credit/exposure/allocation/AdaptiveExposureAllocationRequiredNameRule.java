package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureAllocationRequiredNameRule(String message) implements AdaptiveExposureAllocationRule {
    @Override
    public List<String> check(AdaptiveExposureAllocation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
