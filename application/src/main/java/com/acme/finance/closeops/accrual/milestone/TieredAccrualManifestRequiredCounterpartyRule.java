package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record TieredAccrualManifestRequiredCounterpartyRule(String message) implements TieredAccrualManifestRule {
    @Override
    public List<String> check(TieredAccrualManifest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
