package com.acme.finance.regreport.statutoryreturn.group;

public final class StatutoryReturnGroups {
    private StatutoryReturnGroups() {}

    /** Starts a statutory return group in status idle. */
    public static StatutoryReturnGroup newStatutoryReturnGroup(String code, String label) {
        return new StatutoryReturnGroup(code, label, "", "", "", 0.0, 0, 0, 0, 0, 0.0, StatutoryReturnGroupStatus.IDLE);
    }
}
