package com.acme.finance.taxops.taxlot.group;

public final class DefaultTaxLotGroups {
    private DefaultTaxLotGroups() {}

    /** Starts a default tax lot group in status draft. */
    public static DefaultTaxLotGroup newDefaultTaxLotGroup(String code, String label) {
        return new DefaultTaxLotGroup(code, label, "", 0, "", "", 0.0, DefaultTaxLotGroupStatus.DRAFT);
    }
}
