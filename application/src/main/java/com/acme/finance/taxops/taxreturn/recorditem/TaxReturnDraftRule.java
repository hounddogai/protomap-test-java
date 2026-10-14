package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;

/** A rule a tax return draft must pass. Check returns its problems, or none. */
public interface TaxReturnDraftRule {
    List<String> check(TaxReturnDraft item);
}
