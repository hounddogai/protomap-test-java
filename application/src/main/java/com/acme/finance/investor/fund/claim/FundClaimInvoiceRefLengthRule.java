package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundClaimInvoiceRefLengthRule(int maxLength) implements FundClaimRule {
    @Override
    public List<String> check(FundClaim item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
