package com.acme.finance.regreport.submission.draft;

public final class AdaptiveSubmissionDrafts {
    private AdaptiveSubmissionDrafts() {}

    /** Starts a adaptive submission draft in status planned. */
    public static AdaptiveSubmissionDraft newAdaptiveSubmissionDraft(String code, String name) {
        return new AdaptiveSubmissionDraft(code, name, 0.0, 0, 0.0, 0, 0, 0.0, AdaptiveSubmissionDraftStatus.PLANNED);
    }
}
