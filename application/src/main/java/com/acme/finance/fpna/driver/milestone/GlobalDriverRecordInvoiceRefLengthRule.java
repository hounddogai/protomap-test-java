package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverRecordInvoiceRefLengthRule(int maxLength) implements GlobalDriverRecordRule {
    @Override
    public List<String> check(GlobalDriverRecord item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
