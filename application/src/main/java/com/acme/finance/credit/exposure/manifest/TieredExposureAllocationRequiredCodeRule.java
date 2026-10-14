package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureAllocationRequiredCodeRule(String message) implements TieredExposureAllocationRule {
    @Override
    public List<String> check(TieredExposureAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
