package com.acme.finance.taxops.withholding.baseline;

public final class WithholdingTargets {
    private WithholdingTargets() {}

    /** Starts a withholding target in status created. */
    public static WithholdingTarget newWithholdingTarget(String code, String name) {
        return new WithholdingTarget(code, name, false, 0, 0.0, 0, WithholdingTargetStatus.CREATED);
    }
}
