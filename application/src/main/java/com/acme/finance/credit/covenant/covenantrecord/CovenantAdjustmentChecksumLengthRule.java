package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record CovenantAdjustmentChecksumLengthRule(int maxLength) implements CovenantAdjustmentRule {
    @Override
    public List<String> check(CovenantAdjustment item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
