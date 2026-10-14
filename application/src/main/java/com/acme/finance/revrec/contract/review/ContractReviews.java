package com.acme.finance.revrec.contract.review;

public final class ContractReviews {
    private ContractReviews() {}

    /** Starts a contract review in status requested. */
    public static ContractReview newContractReview(String code, String name) {
        return new ContractReview(code, name, 0, 0.0, 0, "", 0.0, "", 0, "", ContractReviewStatus.REQUESTED);
    }
}
