package com.acme.finance.regreport.statutoryreturn.entry;

public final class StatutoryReturnProfiles {
    private StatutoryReturnProfiles() {}

    /** Starts a statutory return profile in status requested. */
    public static StatutoryReturnProfile newStatutoryReturnProfile(String code, String name) {
        return new StatutoryReturnProfile(code, name, "", 0, 0.0, "", "", StatutoryReturnProfileStatus.REQUESTED);
    }
}
