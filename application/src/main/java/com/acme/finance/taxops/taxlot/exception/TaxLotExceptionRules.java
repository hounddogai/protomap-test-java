package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotExceptionRules {
    private TaxLotExceptionRules() {}

    public static TaxLotExceptionValidator defaultTaxLotExceptionValidator() {
        return new TaxLotExceptionValidator(
                new ArrayList<>(List.of(
                        new TaxLotExceptionBookingDateRangeRule(80, 120),
                        new TaxLotExceptionRequiredCodeRule("tax lot exception needs an entry"),
                        new TaxLotExceptionRequiredChannelRule("tax lot exception needs a value"),
                        new TaxLotExceptionExposureRangeRule(0.2, 4233.6),
                        new TaxLotExceptionRequiredNameRule("tax lot exception needs an entry"),
                        new TaxLotExceptionRequiredFiscalPeriodRule("tax lot exception needs this field"))));
    }
}
