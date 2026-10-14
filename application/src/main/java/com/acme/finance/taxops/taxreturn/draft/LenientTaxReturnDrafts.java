package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;

public final class LenientTaxReturnDrafts {
    private LenientTaxReturnDrafts() {}

    /** Starts a lenient tax return draft in status planned. */
    public static LenientTaxReturnDraft newLenientTaxReturnDraft(String code, String label) {
        return new LenientTaxReturnDraft(
                code,
                label,
                "",
                "",
                0.0,
                new ArrayList<>(),
                "",
                0,
                0.0,
                0,
                LenientTaxReturnDraftStatus.PLANNED);
    }
}
