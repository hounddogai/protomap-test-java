package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;

public final class DriverBaselines {
    private DriverBaselines() {}

    /** Starts a driver baseline in status new. */
    public static DriverBaseline newDriverBaseline(String code, String title) {
        return new DriverBaseline(
                code,
                title,
                new ArrayList<>(),
                "",
                0,
                0,
                false,
                "",
                0.0,
                "",
                DriverBaselineStatus.NEW);
    }
}
