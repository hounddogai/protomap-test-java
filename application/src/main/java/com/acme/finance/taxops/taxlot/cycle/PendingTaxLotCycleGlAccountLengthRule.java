package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCycleGlAccountLengthRule(int maxLength) implements PendingTaxLotCycleRule {
    @Override
    public List<String> check(PendingTaxLotCycle item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
