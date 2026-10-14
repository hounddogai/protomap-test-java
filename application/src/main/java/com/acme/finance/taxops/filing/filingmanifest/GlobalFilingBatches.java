package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;

public final class GlobalFilingBatches {
    private GlobalFilingBatches() {}

    /** Starts a global filing batch in status planned. */
    public static GlobalFilingBatch newGlobalFilingBatch(String code, String name) {
        return new GlobalFilingBatch(
                code,
                name,
                0,
                0,
                "",
                0,
                "",
                new ArrayList<>(),
                0,
                false,
                "",
                GlobalFilingBatchStatus.PLANNED);
    }
}
