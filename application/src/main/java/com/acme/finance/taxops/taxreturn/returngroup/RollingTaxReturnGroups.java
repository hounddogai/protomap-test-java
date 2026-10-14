package com.acme.finance.taxops.taxreturn.returngroup;

public final class RollingTaxReturnGroups {
    private RollingTaxReturnGroups() {}

    /** Starts a rolling tax return group in status idle. */
    public static RollingTaxReturnGroup newRollingTaxReturnGroup(String code, String label) {
        return new RollingTaxReturnGroup(code, label, 0.0, "", 0, 0, "", RollingTaxReturnGroupStatus.IDLE);
    }
}
