package com.acme.finance.spendctl.policybreach.forecast;

public final class PolicyBreachAllocations {
    private PolicyBreachAllocations() {}

    /** Starts a policy breach allocation in status planned. */
    public static PolicyBreachAllocation newPolicyBreachAllocation(String code, String title) {
        return new PolicyBreachAllocation(
                code,
                title,
                0.0,
                0,
                "",
                "",
                false,
                "",
                0,
                PolicyBreachAllocationStatus.PLANNED);
    }
}
