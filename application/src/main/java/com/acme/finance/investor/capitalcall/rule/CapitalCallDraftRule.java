package com.acme.finance.investor.capitalcall.rule;

import java.util.List;

/** A rule a capital call draft must pass. Check returns its problems, or none. */
public interface CapitalCallDraftRule {
    List<String> check(CapitalCallDraft item);
}
