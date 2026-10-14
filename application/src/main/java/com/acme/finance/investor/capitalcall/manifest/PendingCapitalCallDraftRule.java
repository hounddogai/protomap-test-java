package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;

/** A rule a pending capital call draft must pass. Check returns its problems, or none. */
public interface PendingCapitalCallDraftRule {
    List<String> check(PendingCapitalCallDraft item);
}
