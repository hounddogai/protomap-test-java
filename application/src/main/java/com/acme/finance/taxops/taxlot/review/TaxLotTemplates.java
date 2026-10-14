package com.acme.finance.taxops.taxlot.review;

public final class TaxLotTemplates {
    private TaxLotTemplates() {}

    /** Starts a tax lot template in status draft. */
    public static TaxLotTemplate newTaxLotTemplate(String code, String name) {
        return new TaxLotTemplate(code, name, "", false, "", 0, 0.0, "", TaxLotTemplateStatus.DRAFT);
    }
}
