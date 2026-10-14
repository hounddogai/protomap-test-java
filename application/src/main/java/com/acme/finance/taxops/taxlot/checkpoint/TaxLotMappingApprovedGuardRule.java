package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record TaxLotMappingApprovedGuardRule(int limit) implements TaxLotMappingRule {
    @Override
    public List<String> check(TaxLotMapping item) {
        if (item.isApproved() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while approved", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
