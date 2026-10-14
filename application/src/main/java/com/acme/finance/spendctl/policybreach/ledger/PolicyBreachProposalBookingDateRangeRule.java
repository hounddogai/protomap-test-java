package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachProposalBookingDateRangeRule(int min, int max) implements PolicyBreachProposalRule {
    @Override
    public List<String> check(PolicyBreachProposal item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
