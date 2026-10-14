package com.acme.finance.investor.capitalcall.metric;

import java.util.List;

/** A rule a default capital call draft must pass. Check returns its problems, or none. */
public interface DefaultCapitalCallDraftRule {
    List<String> check(DefaultCapitalCallDraft item);
}
