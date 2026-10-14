package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseProposalCodeLengthRule(int maxLength) implements PeriodCloseProposalRule {
    @Override
    public List<String> check(PeriodCloseProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
