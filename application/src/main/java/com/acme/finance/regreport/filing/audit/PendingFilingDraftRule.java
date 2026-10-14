package com.acme.finance.regreport.filing.audit;

import java.util.List;

/** A rule a pending filing draft must pass. Check returns its problems, or none. */
public interface PendingFilingDraftRule {
    List<String> check(PendingFilingDraft item);
}
