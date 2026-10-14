package com.acme.finance.regreport.filing.variance;

public final class FilingPolicies {
    private FilingPolicies() {}

    /** Starts a filing policy in status created. */
    public static FilingPolicy newFilingPolicy(String code, String title) {
        return new FilingPolicy(code, title, 0.0, 0.0, 0, "", "", 0.0, "", "", 0, FilingPolicyStatus.CREATED);
    }
}
