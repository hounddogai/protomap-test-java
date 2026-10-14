package com.acme.finance.leasing.amortization.draft;

import java.util.List;

/** A rule a amortization draft must pass. Check returns its problems, or none. */
public interface AmortizationDraftRule {
    List<String> check(AmortizationDraft item);
}
