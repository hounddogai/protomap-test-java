package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationAgreementRequiredLabelRule(String message) implements RegionalAllocationAgreementRule {
    @Override
    public List<String> check(RegionalAllocationAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
