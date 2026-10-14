package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingThresholdRequiredLedgerCodeRule(
        String message) implements GlobalWithholdingThresholdRule {
    @Override
    public List<String> check(GlobalWithholdingThreshold item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
