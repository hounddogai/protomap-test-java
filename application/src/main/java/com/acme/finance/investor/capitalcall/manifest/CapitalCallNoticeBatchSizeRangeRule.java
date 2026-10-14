package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallNoticeBatchSizeRangeRule(int min, int max) implements CapitalCallNoticeRule {
    @Override
    public List<String> check(CapitalCallNotice item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
