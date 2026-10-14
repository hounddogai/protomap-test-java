package com.acme.finance.taxops.taxreturn.policy;

public final class SeasonalTaxReturnTemplates {
    private SeasonalTaxReturnTemplates() {}

    /** Starts a seasonal tax return template in status proposed. */
    public static SeasonalTaxReturnTemplate newSeasonalTaxReturnTemplate(String code, String title) {
        return new SeasonalTaxReturnTemplate(code, title, "", 0.0, "", SeasonalTaxReturnTemplateStatus.PROPOSED);
    }
}
