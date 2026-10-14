package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public record WithholdingLedgerArchivedGuardRule(double limit) implements WithholdingLedgerRule {
    @Override
    public List<String> check(WithholdingLedger item) {
        if (item.isArchived() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while archived", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
