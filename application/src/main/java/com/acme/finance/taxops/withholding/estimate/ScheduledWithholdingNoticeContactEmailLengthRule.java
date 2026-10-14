package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledWithholdingNoticeContactEmailLengthRule(
        int maxLength) implements ScheduledWithholdingNoticeRule {
    @Override
    public List<String> check(ScheduledWithholdingNotice item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
