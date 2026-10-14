package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public record WithholdingReservationApprovedGuardRule(int limit) implements WithholdingReservationRule {
    @Override
    public List<String> check(WithholdingReservation item) {
        if (item.isApproved() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while approved", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
