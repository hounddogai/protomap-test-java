package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScoreArchivedGuardRule(double limit) implements WithholdingScoreRule {
    @Override
    public List<String> check(WithholdingScore item) {
        if (item.isArchived() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ratio %s exceeds %s while archived", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
