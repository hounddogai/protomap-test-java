package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralSnapshotRequiredEntityCodeRule(String message) implements TieredDeferralSnapshotRule {
    @Override
    public List<String> check(TieredDeferralSnapshot item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
