package com.acme.finance.regreport.submission.profile;

public final class SeasonalSubmissionBatches {
    private SeasonalSubmissionBatches() {}

    /** Starts a seasonal submission batch in status created. */
    public static SeasonalSubmissionBatch newSeasonalSubmissionBatch(String code, String title) {
        return new SeasonalSubmissionBatch(code, title, "", 0.0, 0, SeasonalSubmissionBatchStatus.CREATED);
    }
}
