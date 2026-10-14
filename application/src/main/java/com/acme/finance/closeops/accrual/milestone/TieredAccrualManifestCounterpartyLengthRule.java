package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record TieredAccrualManifestCounterpartyLengthRule(int maxLength) implements TieredAccrualManifestRule {
    @Override
    public List<String> check(TieredAccrualManifest item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
