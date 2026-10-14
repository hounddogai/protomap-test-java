package com.acme.finance.spendctl.receipt.rule;

import java.util.ArrayList;
import java.util.List;

public record ReceiptRuleArchivedGuardRule(double limit) implements ReceiptRuleRule {
    @Override
    public List<String> check(ReceiptRule item) {
        if (item.isArchived() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while archived", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
