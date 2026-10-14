package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public record PoolRecordArchivedGuardRule(double limit) implements PoolRecordRule {
    @Override
    public List<String> check(PoolRecord item) {
        if (item.isArchived() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while archived", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
