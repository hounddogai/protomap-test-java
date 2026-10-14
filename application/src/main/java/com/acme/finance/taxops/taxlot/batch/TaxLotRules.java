package com.acme.finance.taxops.taxlot.batch;

public final class TaxLotRules {
    private TaxLotRules() {}

    /** Starts a tax lot rule in status new. */
    public static TaxLotRule newTaxLotRule(String code, String name) {
        return new TaxLotRule(code, name, 0.0, "", 0.0, TaxLotRuleStatus.NEW);
    }
}
