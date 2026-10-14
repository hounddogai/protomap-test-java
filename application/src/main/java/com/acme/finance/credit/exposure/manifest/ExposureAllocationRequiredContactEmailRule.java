package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record ExposureAllocationRequiredContactEmailRule(String message) implements ExposureAllocationRule {
    @Override
    public List<String> check(ExposureAllocation item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
