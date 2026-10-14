package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAttestationBaselineRequiredTitleRule(
        String message) implements ScheduledAttestationBaselineRule {
    @Override
    public List<String> check(ScheduledAttestationBaseline item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
