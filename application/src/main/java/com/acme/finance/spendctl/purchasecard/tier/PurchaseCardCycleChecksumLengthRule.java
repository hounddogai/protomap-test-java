package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCycleChecksumLengthRule(int maxLength) implements PurchaseCardCycleRule {
    @Override
    public List<String> check(PurchaseCardCycle item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
