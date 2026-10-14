package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.List;

/** A rule a adaptive statutory return draft must pass. Check returns its problems, or none. */
public interface AdaptiveStatutoryReturnDraftRule {
    List<String> check(AdaptiveStatutoryReturnDraft item);
}
