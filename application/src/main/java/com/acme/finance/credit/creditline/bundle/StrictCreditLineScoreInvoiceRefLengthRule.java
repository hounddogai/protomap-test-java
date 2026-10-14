package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictCreditLineScoreInvoiceRefLengthRule(int maxLength) implements StrictCreditLineScoreRule {
    @Override
    public List<String> check(StrictCreditLineScore item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
