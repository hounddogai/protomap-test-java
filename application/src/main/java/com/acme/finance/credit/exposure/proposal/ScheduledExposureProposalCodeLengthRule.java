package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledExposureProposalCodeLengthRule(int maxLength) implements ScheduledExposureProposalRule {
    @Override
    public List<String> check(ScheduledExposureProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
