package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundWindowInvoiceRefLengthRule(int maxLength) implements FundWindowRule {
    @Override
    public List<String> check(FundWindow item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
