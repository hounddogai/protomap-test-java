package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;

/** A rule a pending deferral draft must pass. Check returns its problems, or none. */
public interface PendingDeferralDraftRule {
    List<String> check(PendingDeferralDraft item);
}
