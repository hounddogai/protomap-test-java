package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.HashMap;

public final class TieredSubmissionThresholds {
    private TieredSubmissionThresholds() {}

    /** Starts a tiered submission threshold in status planned. */
    public static TieredSubmissionThreshold newTieredSubmissionThreshold(String code, String name) {
        return new TieredSubmissionThreshold(
                code,
                name,
                "",
                "",
                new HashMap<>(),
                new ArrayList<>(),
                "",
                false,
                "",
                0.0,
                0,
                TieredSubmissionThresholdStatus.PLANNED);
    }
}
