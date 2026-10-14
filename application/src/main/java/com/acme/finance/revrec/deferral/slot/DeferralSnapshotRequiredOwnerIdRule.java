package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public record DeferralSnapshotRequiredOwnerIdRule(String message) implements DeferralSnapshotRule {
    @Override
    public List<String> check(DeferralSnapshot item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
