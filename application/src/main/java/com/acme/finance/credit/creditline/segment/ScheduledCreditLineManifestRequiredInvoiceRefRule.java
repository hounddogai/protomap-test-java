package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCreditLineManifestRequiredInvoiceRefRule(
        String message) implements ScheduledCreditLineManifestRule {
    @Override
    public List<String> check(ScheduledCreditLineManifest item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
