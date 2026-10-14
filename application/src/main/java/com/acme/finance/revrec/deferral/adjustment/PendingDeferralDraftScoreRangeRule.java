package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PendingDeferralDraftScoreRangeRule(double min, double max) implements PendingDeferralDraftRule {
    @Override
    public List<String> check(PendingDeferralDraft item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
