package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotAgreementTitleLengthRule(int maxLength) implements StrictTaxLotAgreementRule {
    @Override
    public List<String> check(StrictTaxLotAgreement item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
