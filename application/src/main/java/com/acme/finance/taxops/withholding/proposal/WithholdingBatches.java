package com.acme.finance.taxops.withholding.proposal;

public final class WithholdingBatches {
    private WithholdingBatches() {}

    /** Starts a withholding batch in status planned. */
    public static WithholdingBatch newWithholdingBatch(String code, String label) {
        return new WithholdingBatch(code, label, 0.0, 0.0, "", "", 0, WithholdingBatchStatus.PLANNED);
    }
}
