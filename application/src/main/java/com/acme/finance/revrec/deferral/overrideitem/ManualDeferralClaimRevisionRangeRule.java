package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralClaimRevisionRangeRule(int min, int max) implements ManualDeferralClaimRule {
    @Override
    public List<String> check(ManualDeferralClaim item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
