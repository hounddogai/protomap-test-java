package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PendingDeferralDraftActiveGuardRule(double limit) implements PendingDeferralDraftRule {
    @Override
    public List<String> check(PendingDeferralDraft item) {
        if (item.isActive() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while active", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
