package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnProposalCodeLengthRule(int maxLength) implements ScheduledTaxReturnProposalRule {
    @Override
    public List<String> check(ScheduledTaxReturnProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
