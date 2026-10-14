package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public record SweepNoticeRequiredCodeRule(String message) implements SweepNoticeRule {
    @Override
    public List<String> check(SweepNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
