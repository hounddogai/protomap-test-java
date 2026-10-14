package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleScoreArchivedGuardRule(double limit) implements PaymentScheduleScoreRule {
    @Override
    public List<String> check(PaymentScheduleScore item) {
        if (item.isArchived() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while archived", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
