package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record BatchedFilingAuditChannelLengthRule(int maxLength) implements BatchedFilingAuditRule {
    @Override
    public List<String> check(BatchedFilingAudit item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
