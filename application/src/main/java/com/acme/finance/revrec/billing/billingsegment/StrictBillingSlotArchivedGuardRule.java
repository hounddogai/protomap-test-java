package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record StrictBillingSlotArchivedGuardRule(int limit) implements StrictBillingSlotRule {
    @Override
    public List<String> check(StrictBillingSlot item) {
        if (item.isArchived() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while archived", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
