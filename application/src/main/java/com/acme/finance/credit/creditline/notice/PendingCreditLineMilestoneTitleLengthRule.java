package com.acme.finance.credit.creditline.notice;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineMilestoneTitleLengthRule(int maxLength) implements PendingCreditLineMilestoneRule {
    @Override
    public List<String> check(PendingCreditLineMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
