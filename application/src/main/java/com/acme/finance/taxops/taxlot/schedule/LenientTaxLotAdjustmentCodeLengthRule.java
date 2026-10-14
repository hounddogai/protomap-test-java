package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record LenientTaxLotAdjustmentCodeLengthRule(int maxLength) implements LenientTaxLotAdjustmentRule {
    @Override
    public List<String> check(LenientTaxLotAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
