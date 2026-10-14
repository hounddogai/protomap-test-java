package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.ArrayList;
import java.util.List;

public record LenientScheduleSummaryContactEmailLengthRule(int maxLength) implements LenientScheduleSummaryRule {
    @Override
    public List<String> check(LenientScheduleSummary item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
