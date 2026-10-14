package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPlanVersionRequestLedgerCodeLengthRule(
        int maxLength) implements ScheduledPlanVersionRequestRule {
    @Override
    public List<String> check(ScheduledPlanVersionRequest item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
