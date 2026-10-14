package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public record RenewalProposalDiscountRangeRule(double min, double max) implements RenewalProposalRule {
    @Override
    public List<String> check(RenewalProposal item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
