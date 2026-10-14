package com.acme.finance.taxops.taxreturn.group;

import java.util.HashMap;

public final class TaxReturnGroups {
    private TaxReturnGroups() {}

    /** Starts a tax return group in status created. */
    public static TaxReturnGroup newTaxReturnGroup(String code, String label) {
        return new TaxReturnGroup(code, label, 0, 0, false, "", 0, 0, new HashMap<>(), 0, TaxReturnGroupStatus.CREATED);
    }
}
