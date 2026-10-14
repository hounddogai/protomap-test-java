package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxLotThresholdRequiredCodeRule(String message) implements PrimaryTaxLotThresholdRule {
    @Override
    public List<String> check(PrimaryTaxLotThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
