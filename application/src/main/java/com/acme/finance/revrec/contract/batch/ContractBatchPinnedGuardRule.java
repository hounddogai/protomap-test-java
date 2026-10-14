package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record ContractBatchPinnedGuardRule(double limit) implements ContractBatchRule {
    @Override
    public List<String> check(ContractBatch item) {
        if (item.isPinned() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while pinned", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
