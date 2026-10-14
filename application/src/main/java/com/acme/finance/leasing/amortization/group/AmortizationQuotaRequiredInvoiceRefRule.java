package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationQuotaRequiredInvoiceRefRule(String message) implements AmortizationQuotaRule {
    @Override
    public List<String> check(AmortizationQuota item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
