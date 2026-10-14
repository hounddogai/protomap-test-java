package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationBaselineFxRateRangeRule(double min, double max) implements AttestationBaselineRule {
    @Override
    public List<String> check(AttestationBaseline item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
