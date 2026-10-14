package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendDraftTitleLengthRule(int maxLength) implements VendorSpendDraftRule {
    @Override
    public List<String> check(VendorSpendDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
