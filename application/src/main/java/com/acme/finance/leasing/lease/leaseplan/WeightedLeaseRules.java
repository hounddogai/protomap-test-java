package com.acme.finance.leasing.lease.leaseplan;

public final class WeightedLeaseRules {
    private WeightedLeaseRules() {}

    /** Starts a weighted lease rule in status planned. */
    public static WeightedLeaseRule newWeightedLeaseRule(String code, String label) {
        return new WeightedLeaseRule(code, label, 0.0, "", 0, 0.0, "", 0.0, 0, "", WeightedLeaseRuleStatus.PLANNED);
    }
}
