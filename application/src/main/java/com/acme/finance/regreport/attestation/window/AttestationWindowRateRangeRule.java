package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public record AttestationWindowRateRangeRule(double min, double max) implements AttestationWindowRule {
    @Override
    public List<String> check(AttestationWindow item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
