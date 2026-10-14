package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;

/** A rule a strict statutory return draft must pass. Check returns its problems, or none. */
public interface StrictStatutoryReturnDraftRule {
    List<String> check(StrictStatutoryReturnDraft item);
}
