package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.List;

/** A rule a statutory return draft must pass. Check returns its problems, or none. */
public interface StatutoryReturnDraftRule {
    List<String> check(StatutoryReturnDraft item);
}
