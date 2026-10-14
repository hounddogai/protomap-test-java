package com.acme.finance.taxops.filing.filingclaim;

import java.util.List;

/** A rule a filing draft must pass. Check returns its problems, or none. */
public interface FilingDraftRule {
    List<String> check(FilingDraft item);
}
