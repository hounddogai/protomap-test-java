package com.acme.finance.spendctl.policybreach.adjustment;

public final class PolicyBreachDigests {
    private PolicyBreachDigests() {}

    /** Starts a policy breach digest in status created. */
    public static PolicyBreachDigest newPolicyBreachDigest(String code, String title) {
        return new PolicyBreachDigest(
                code,
                title,
                0.0,
                0,
                false,
                0,
                0.0,
                "",
                "",
                0,
                0,
                PolicyBreachDigestStatus.CREATED);
    }
}
