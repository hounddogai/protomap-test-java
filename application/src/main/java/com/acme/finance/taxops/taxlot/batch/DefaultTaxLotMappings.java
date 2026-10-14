package com.acme.finance.taxops.taxlot.batch;

public final class DefaultTaxLotMappings {
    private DefaultTaxLotMappings() {}

    /** Starts a default tax lot mapping in status created. */
    public static DefaultTaxLotMapping newDefaultTaxLotMapping(String code, String name) {
        return new DefaultTaxLotMapping(
                code,
                name,
                0.0,
                0.0,
                0.0,
                0.0,
                false,
                false,
                0.0,
                DefaultTaxLotMappingStatus.CREATED);
    }
}
