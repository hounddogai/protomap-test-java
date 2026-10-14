package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;

/** A rule a lenient tax return draft must pass. Check returns its problems, or none. */
public interface LenientTaxReturnDraftRule {
    List<String> check(LenientTaxReturnDraft item);
}
