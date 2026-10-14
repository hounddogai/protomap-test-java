package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseRequestContactEmailLengthRule(
        int maxLength) implements ScheduledRightOfUseRequestRule {
    @Override
    public List<String> check(ScheduledRightOfUseRequest item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
