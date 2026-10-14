package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledStatutoryReturnRecordTitleLengthRule(
        int maxLength) implements ScheduledStatutoryReturnRecordRule {
    @Override
    public List<String> check(ScheduledStatutoryReturnRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
