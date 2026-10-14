package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationManifestRequiredCounterpartyRule(String message) implements ReconciliationManifestRule {
    @Override
    public List<String> check(ReconciliationManifest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
