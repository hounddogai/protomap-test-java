package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.HashMap;

public final class RegionalSubmissionThresholds {
    private RegionalSubmissionThresholds() {}

    /** Starts a regional submission threshold in status created. */
    public static RegionalSubmissionThreshold newRegionalSubmissionThreshold(String code, String title) {
        return new RegionalSubmissionThreshold(
                code,
                title,
                0,
                0.0,
                new HashMap<>(),
                0,
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                "",
                RegionalSubmissionThresholdStatus.CREATED);
    }
}
