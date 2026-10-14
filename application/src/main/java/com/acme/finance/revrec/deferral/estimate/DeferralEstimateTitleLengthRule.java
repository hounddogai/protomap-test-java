package com.acme.finance.revrec.deferral.estimate;

import java.util.ArrayList;
import java.util.List;

public record DeferralEstimateTitleLengthRule(int maxLength) implements DeferralEstimateRule {
    @Override
    public List<String> check(DeferralEstimate item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
