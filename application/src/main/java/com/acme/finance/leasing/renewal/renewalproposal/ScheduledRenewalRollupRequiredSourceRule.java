package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRenewalRollupRequiredSourceRule(String message) implements ScheduledRenewalRollupRule {
    @Override
    public List<String> check(ScheduledRenewalRollup item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
