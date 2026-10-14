package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingNoticeRequiredTitleRule(String message) implements StrictFilingNoticeRule {
    @Override
    public List<String> check(StrictFilingNotice item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
