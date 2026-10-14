package com.acme.finance.closeops.periodclose.closewindow;

public final class GlobalPeriodCloseMappings {
    private GlobalPeriodCloseMappings() {}

    /** Starts a global period close mapping in status requested. */
    public static GlobalPeriodCloseMapping newGlobalPeriodCloseMapping(String code, String title) {
        return new GlobalPeriodCloseMapping(
                code,
                title,
                "",
                0,
                false,
                0.0,
                "",
                0,
                "",
                GlobalPeriodCloseMappingStatus.REQUESTED);
    }
}
