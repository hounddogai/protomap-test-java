package com.acme.finance.taxops.taxlot.exception;

public final class TaxLotExceptions {
    private TaxLotExceptions() {}

    /** Starts a tax lot exception in status draft. */
    public static TaxLotException newTaxLotException(String code, String name) {
        return new TaxLotException(code, name, 0, "", "", 0.0, 0, 0, "", 0, TaxLotExceptionStatus.DRAFT);
    }
}
