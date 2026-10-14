package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationAgreementRules {
    private RegionalAllocationAgreementRules() {}

    public static RegionalAllocationAgreementValidator defaultRegionalAllocationAgreementValidator() {
        return new RegionalAllocationAgreementValidator(
                new ArrayList<>(List.of(
                        new RegionalAllocationAgreementCodeLengthRule(120),
                        new RegionalAllocationAgreementLabelLengthRule(64),
                        new RegionalAllocationAgreementRequiredInvoiceRefRule("regional allocation agreement needs this field"),
                        new RegionalAllocationAgreementAllowedCodeRule(new ArrayList<>(List.of("fallback"))),
                        new RegionalAllocationAgreementRequiredLabelRule("regional allocation agreement needs this field"))));
    }
}
