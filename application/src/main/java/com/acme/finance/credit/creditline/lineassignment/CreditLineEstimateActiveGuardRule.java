package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record CreditLineEstimateActiveGuardRule(int limit) implements CreditLineEstimateRule {
    @Override
    public List<String> check(CreditLineEstimate item) {
        if (item.isActive() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while active", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
