package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record GlobalReceiptReservationArchivedGuardRule(double limit) implements GlobalReceiptReservationRule {
    @Override
    public List<String> check(GlobalReceiptReservation item) {
        if (item.isArchived() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while archived", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
