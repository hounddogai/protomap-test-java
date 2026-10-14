package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record PrimaryContractCycleArchivedGuardRule(double limit) implements PrimaryContractCycleRule {
    @Override
    public List<String> check(PrimaryContractCycle item) {
        if (item.isArchived() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while archived", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
