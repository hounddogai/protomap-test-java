package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public final class SeasonalStatutoryReturnBundles {
    private SeasonalStatutoryReturnBundles() {}

    /** Starts a seasonal statutory return bundle in status open. */
    public static SeasonalStatutoryReturnBundle newSeasonalStatutoryReturnBundle(String code, String name) {
        return new SeasonalStatutoryReturnBundle(
                code,
                name,
                0,
                0.0,
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                SeasonalStatutoryReturnBundleStatus.OPEN);
    }
}
