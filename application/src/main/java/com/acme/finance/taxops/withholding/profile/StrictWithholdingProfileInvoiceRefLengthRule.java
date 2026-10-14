package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictWithholdingProfileInvoiceRefLengthRule(int maxLength) implements StrictWithholdingProfileRule {
    @Override
    public List<String> check(StrictWithholdingProfile item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
