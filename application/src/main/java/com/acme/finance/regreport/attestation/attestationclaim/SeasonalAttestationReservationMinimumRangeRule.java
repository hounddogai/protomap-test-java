package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAttestationReservationMinimumRangeRule(
        double min,
        double max) implements SeasonalAttestationReservationRule {
    @Override
    public List<String> check(SeasonalAttestationReservation item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
