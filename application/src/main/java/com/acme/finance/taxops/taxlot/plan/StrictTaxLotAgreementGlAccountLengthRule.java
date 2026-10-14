package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotAgreementGlAccountLengthRule(int maxLength) implements StrictTaxLotAgreementRule {
    @Override
    public List<String> check(StrictTaxLotAgreement item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
