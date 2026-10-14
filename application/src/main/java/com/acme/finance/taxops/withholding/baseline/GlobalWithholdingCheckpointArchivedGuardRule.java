package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingCheckpointArchivedGuardRule(int limit) implements GlobalWithholdingCheckpointRule {
    @Override
    public List<String> check(GlobalWithholdingCheckpoint item) {
        if (item.isArchived() && item.getGraceDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("grace days %s exceeds %s while archived", item.getGraceDays(), limit)));
        }
        return new ArrayList<>();
    }
}
