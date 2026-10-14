package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRenewalRollupSourceLengthRule(int maxLength) implements ScheduledRenewalRollupRule {
    @Override
    public List<String> check(ScheduledRenewalRollup item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
