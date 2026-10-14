package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.List;

public record ExposureSlotRequiredCostCenterRule(String message) implements ExposureSlotRule {
    @Override
    public List<String> check(ExposureSlot item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
