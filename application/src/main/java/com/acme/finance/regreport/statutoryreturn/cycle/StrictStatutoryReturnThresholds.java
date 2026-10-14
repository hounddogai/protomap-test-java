package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.HashMap;

public final class StrictStatutoryReturnThresholds {
    private StrictStatutoryReturnThresholds() {}

    /** Starts a strict statutory return threshold in status planned. */
    public static StrictStatutoryReturnThreshold newStrictStatutoryReturnThreshold(String code, String title) {
        return new StrictStatutoryReturnThreshold(
                code,
                title,
                "",
                "",
                new HashMap<>(),
                0.0,
                "",
                0,
                0,
                StrictStatutoryReturnThresholdStatus.PLANNED);
    }
}
