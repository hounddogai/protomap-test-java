package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotCheckpointExternalRefLengthRule(int maxLength) implements ScheduledTaxLotCheckpointRule {
    @Override
    public List<String> check(ScheduledTaxLotCheckpoint item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
