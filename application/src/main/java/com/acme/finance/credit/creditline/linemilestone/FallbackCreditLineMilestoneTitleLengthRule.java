package com.acme.finance.credit.creditline.linemilestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineMilestoneTitleLengthRule(int maxLength) implements FallbackCreditLineMilestoneRule {
    @Override
    public List<String> check(FallbackCreditLineMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
