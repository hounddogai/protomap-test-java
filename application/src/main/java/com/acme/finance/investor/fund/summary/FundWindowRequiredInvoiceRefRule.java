package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundWindowRequiredInvoiceRefRule(String message) implements FundWindowRule {
    @Override
    public List<String> check(FundWindow item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
