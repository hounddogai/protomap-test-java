package com.acme.finance.taxops.taxreturn.template;

public final class TaxReturnTemplates {
    private TaxReturnTemplates() {}

    /** Starts a tax return template in status idle. */
    public static TaxReturnTemplate newTaxReturnTemplate(String code, String title) {
        return new TaxReturnTemplate(code, title, 0, 0, "", "", TaxReturnTemplateStatus.IDLE);
    }
}
