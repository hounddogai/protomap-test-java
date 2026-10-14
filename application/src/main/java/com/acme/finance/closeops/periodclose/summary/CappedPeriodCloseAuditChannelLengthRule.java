package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedPeriodCloseAuditChannelLengthRule(int maxLength) implements CappedPeriodCloseAuditRule {
    @Override
    public List<String> check(CappedPeriodCloseAudit item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
