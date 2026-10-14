package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record ReceiptAgreementArchivedGuardRule(double limit) implements ReceiptAgreementRule {
    @Override
    public List<String> check(ReceiptAgreement item) {
        if (item.isArchived() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while archived", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
