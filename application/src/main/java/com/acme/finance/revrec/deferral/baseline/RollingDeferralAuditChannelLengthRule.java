package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record RollingDeferralAuditChannelLengthRule(int maxLength) implements RollingDeferralAuditRule {
    @Override
    public List<String> check(RollingDeferralAudit item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
