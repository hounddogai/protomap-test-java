package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceAgreementInvoiceRefLengthRule(int maxLength) implements RegionalVarianceAgreementRule {
    @Override
    public List<String> check(RegionalVarianceAgreement item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
