package com.acme.finance.regreport.statutoryreturn.returngroup;

public final class SeasonalStatutoryReturnGroups {
    private SeasonalStatutoryReturnGroups() {}

    /** Starts a seasonal statutory return group in status new. */
    public static SeasonalStatutoryReturnGroup newSeasonalStatutoryReturnGroup(String code, String label) {
        return new SeasonalStatutoryReturnGroup(
                code,
                label,
                0,
                "",
                "",
                false,
                "",
                0,
                0.0,
                0.0,
                SeasonalStatutoryReturnGroupStatus.NEW);
    }
}
