package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleProposalCodeLengthRule(int maxLength) implements ScheduleProposalRule {
    @Override
    public List<String> check(ScheduleProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
