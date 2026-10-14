package com.acme.finance.regreport.filing.profile;

public final class FilingProfiles {
    private FilingProfiles() {}

    /** Starts a filing profile in status requested. */
    public static FilingProfile newFilingProfile(String code, String name) {
        return new FilingProfile(code, name, "", "", "", 0, "", FilingProfileStatus.REQUESTED);
    }
}
