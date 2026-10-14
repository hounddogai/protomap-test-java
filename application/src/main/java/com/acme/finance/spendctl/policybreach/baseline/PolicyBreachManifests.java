package com.acme.finance.spendctl.policybreach.baseline;

public final class PolicyBreachManifests {
    private PolicyBreachManifests() {}

    /** Starts a policy breach manifest in status created. */
    public static PolicyBreachManifest newPolicyBreachManifest(String code, String label) {
        return new PolicyBreachManifest(code, label, "", "", 0, 0, false, "", PolicyBreachManifestStatus.CREATED);
    }
}
