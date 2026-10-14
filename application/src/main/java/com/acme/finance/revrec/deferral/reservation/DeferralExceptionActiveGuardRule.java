package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record DeferralExceptionActiveGuardRule(int limit) implements DeferralExceptionRule {
    @Override
    public List<String> check(DeferralException item) {
        if (item.isActive() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while active", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
