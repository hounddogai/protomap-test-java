package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record BatchedSweepNoticeRequiredCodeRule(String message) implements BatchedSweepNoticeRule {
    @Override
    public List<String> check(BatchedSweepNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
