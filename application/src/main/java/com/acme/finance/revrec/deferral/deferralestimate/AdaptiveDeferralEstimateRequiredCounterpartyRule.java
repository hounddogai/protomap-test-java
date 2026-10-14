package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralEstimateRequiredCounterpartyRule(String message) implements AdaptiveDeferralEstimateRule {
    @Override
    public List<String> check(AdaptiveDeferralEstimate item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
