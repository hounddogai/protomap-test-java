package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendNoticeLabelLengthRule(int maxLength) implements VendorSpendNoticeRule {
    @Override
    public List<String> check(VendorSpendNotice item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
