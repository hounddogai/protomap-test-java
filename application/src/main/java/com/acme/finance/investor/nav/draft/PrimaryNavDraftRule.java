package com.acme.finance.investor.nav.draft;

import java.util.List;

/** A rule a primary nav draft must pass. Check returns its problems, or none. */
public interface PrimaryNavDraftRule {
    List<String> check(PrimaryNavDraft item);
}
