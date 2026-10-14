package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationRequestFloorValueRangeRule(
        double min,
        double max) implements StrictAttestationRequestRule {
    @Override
    public List<String> check(StrictAttestationRequest item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
