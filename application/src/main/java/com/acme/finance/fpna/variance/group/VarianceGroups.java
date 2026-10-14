package com.acme.finance.fpna.variance.group;

public final class VarianceGroups {
    private VarianceGroups() {}

    /** Starts a variance group in status created. */
    public static VarianceGroup newVarianceGroup(String code, String title) {
        return new VarianceGroup(code, title, 0.0, 0.0, 0.0, VarianceGroupStatus.CREATED);
    }
}
