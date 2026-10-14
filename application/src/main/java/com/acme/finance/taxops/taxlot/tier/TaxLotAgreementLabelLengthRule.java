package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAgreementLabelLengthRule(int maxLength) implements TaxLotAgreementRule {
    @Override
    public List<String> check(TaxLotAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
