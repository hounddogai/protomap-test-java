package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientFundBatchRequiredInvoiceRefRule(String message) implements LenientFundBatchRule {
    @Override
    public List<String> check(LenientFundBatch item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
