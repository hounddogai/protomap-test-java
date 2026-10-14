package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record PendingSweepNoticeRequiredPhoneRule(String message) implements PendingSweepNoticeRule {
    @Override
    public List<String> check(PendingSweepNotice item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
