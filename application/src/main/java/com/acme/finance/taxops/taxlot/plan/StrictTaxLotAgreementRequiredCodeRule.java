package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotAgreementRequiredCodeRule(String message) implements StrictTaxLotAgreementRule {
    @Override
    public List<String> check(StrictTaxLotAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
