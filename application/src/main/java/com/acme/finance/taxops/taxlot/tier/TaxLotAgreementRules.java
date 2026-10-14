package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotAgreementRules {
    private TaxLotAgreementRules() {}

    public static TaxLotAgreementValidator defaultTaxLotAgreementValidator() {
        return new TaxLotAgreementValidator(
                new ArrayList<>(List.of(
                        new TaxLotAgreementRequiredReviewerRule("tax lot agreement needs an entry"),
                        new TaxLotAgreementRequiredLabelRule("tax lot agreement needs this field"),
                        new TaxLotAgreementReviewerLengthRule(16),
                        new TaxLotAgreementInvoiceRefLengthRule(120),
                        new TaxLotAgreementAllowedReviewerRule(new ArrayList<>(List.of("lenient"))),
                        new TaxLotAgreementLabelLengthRule(64))));
    }
}
