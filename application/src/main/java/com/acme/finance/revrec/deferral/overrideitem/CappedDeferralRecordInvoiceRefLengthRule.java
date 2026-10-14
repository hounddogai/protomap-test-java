package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralRecordInvoiceRefLengthRule(int maxLength) implements CappedDeferralRecordRule {
    @Override
    public List<String> check(CappedDeferralRecord item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
