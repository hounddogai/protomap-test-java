package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnProposalTitleLengthRule(int maxLength) implements ScheduledTaxReturnProposalRule {
    @Override
    public List<String> check(ScheduledTaxReturnProposal item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
