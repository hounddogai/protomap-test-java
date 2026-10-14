package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundClaimRequiredInvoiceRefRule(String message) implements FundClaimRule {
    @Override
    public List<String> check(FundClaim item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
