package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePaymentScheduleScoreArchivedGuardRule(int limit) implements AdaptivePaymentScheduleScoreRule {
    @Override
    public List<String> check(AdaptivePaymentScheduleScore item) {
        if (item.isArchived() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while archived", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
