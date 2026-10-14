package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyBillingSnapshotRequiredCounterpartyRule(String message) implements LegacyBillingSnapshotRule {
    @Override
    public List<String> check(LegacyBillingSnapshot item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
