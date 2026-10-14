package com.acme.finance.credit.rating.agreement;

public final class RatingAgreements {
    private RatingAgreements() {}

    /** Starts a rating agreement in status requested. */
    public static RatingAgreement newRatingAgreement(String code, String name) {
        return new RatingAgreement(code, name, "", 0.0, 0.0, "", RatingAgreementStatus.REQUESTED);
    }
}
