package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingSnapshotArchivedGuardRule(double limit) implements WeightedFilingSnapshotRule {
    @Override
    public List<String> check(WeightedFilingSnapshot item) {
        if (item.isArchived() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while archived", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
