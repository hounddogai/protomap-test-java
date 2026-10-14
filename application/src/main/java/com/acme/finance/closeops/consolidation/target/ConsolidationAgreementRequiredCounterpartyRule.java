package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAgreementRequiredCounterpartyRule(String message) implements ConsolidationAgreementRule {
    @Override
    public List<String> check(ConsolidationAgreement item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
