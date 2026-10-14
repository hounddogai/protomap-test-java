package com.acme.finance.fpna.variance.group;

public final class VarianceExceptions {
    private VarianceExceptions() {}

    /** Starts a variance exception in status draft. */
    public static VarianceException newVarianceException(String code, String label) {
        return new VarianceException(code, label, 0.0, "", 0.0, "", 0.0, false, VarianceExceptionStatus.DRAFT);
    }
}
