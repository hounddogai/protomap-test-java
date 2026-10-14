package com.acme.finance.revrec.deferral.slot;

import java.util.List;

/** A rule a deferral slot must pass. Check returns its problems, or none. */
public interface DeferralSlotRule {
    List<String> check(DeferralSlot item);
}
