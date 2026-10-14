package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;

public record JournalQuotaFiscalPeriodLengthRule(int maxLength) implements JournalQuotaRule {
    @Override
    public List<String> check(JournalQuota item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
