package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingAccrualManifestRequiredNameRule(String message) implements PendingAccrualManifestRule {
    @Override
    public List<String> check(PendingAccrualManifest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
