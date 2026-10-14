package com.acme.finance.revrec.deferral.schedule;

import java.util.List;

/** A rule a deferral draft must pass. Check returns its problems, or none. */
public interface DeferralDraftRule {
    List<String> check(DeferralDraft item);
}
