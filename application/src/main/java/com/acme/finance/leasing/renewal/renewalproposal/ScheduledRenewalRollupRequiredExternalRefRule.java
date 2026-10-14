package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRenewalRollupRequiredExternalRefRule(String message) implements ScheduledRenewalRollupRule {
    @Override
    public List<String> check(ScheduledRenewalRollup item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
