package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAgreementRequiredLabelRule(String message) implements TaxLotAgreementRule {
    @Override
    public List<String> check(TaxLotAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
