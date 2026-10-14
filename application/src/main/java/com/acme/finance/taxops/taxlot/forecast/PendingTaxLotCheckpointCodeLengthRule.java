package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCheckpointCodeLengthRule(int maxLength) implements PendingTaxLotCheckpointRule {
    @Override
    public List<String> check(PendingTaxLotCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
