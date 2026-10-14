package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record PendingSweepNoticeNameLengthRule(int maxLength) implements PendingSweepNoticeRule {
    @Override
    public List<String> check(PendingSweepNotice item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
