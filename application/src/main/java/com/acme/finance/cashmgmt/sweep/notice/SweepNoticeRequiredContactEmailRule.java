package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public record SweepNoticeRequiredContactEmailRule(String message) implements SweepNoticeRule {
    @Override
    public List<String> check(SweepNotice item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
