package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementLedgerExternalRefLengthRule(int maxLength) implements LenientRemeasurementLedgerRule {
    @Override
    public List<String> check(LenientRemeasurementLedger item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
