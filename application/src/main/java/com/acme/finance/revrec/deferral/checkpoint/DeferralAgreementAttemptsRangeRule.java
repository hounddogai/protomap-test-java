package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DeferralAgreementAttemptsRangeRule(int min, int max) implements DeferralAgreementRule {
    @Override
    public List<String> check(DeferralAgreement item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
