package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavQuotaRequiredInvoiceRefRule(String message) implements ScheduledNavQuotaRule {
    @Override
    public List<String> check(ScheduledNavQuota item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
