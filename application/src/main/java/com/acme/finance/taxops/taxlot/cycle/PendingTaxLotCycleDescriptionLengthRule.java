package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCycleDescriptionLengthRule(int maxLength) implements PendingTaxLotCycleRule {
    @Override
    public List<String> check(PendingTaxLotCycle item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
