package com.acme.finance.regreport.filing.baseline;

public final class FilingReviews {
    private FilingReviews() {}

    /** Starts a filing review in status planned. */
    public static FilingReview newFilingReview(String code, String label) {
        return new FilingReview(code, label, 0.0, "", "", "", "", 0, 0.0, 0, 0.0, FilingReviewStatus.PLANNED);
    }
}
