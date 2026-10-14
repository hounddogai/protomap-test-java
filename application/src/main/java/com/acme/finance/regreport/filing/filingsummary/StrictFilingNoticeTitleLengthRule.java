package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingNoticeTitleLengthRule(int maxLength) implements StrictFilingNoticeRule {
    @Override
    public List<String> check(StrictFilingNotice item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
