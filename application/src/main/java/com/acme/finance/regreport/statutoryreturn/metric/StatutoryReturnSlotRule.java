package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;

/** A rule a statutory return slot must pass. Check returns its problems, or none. */
public interface StatutoryReturnSlotRule {
    List<String> check(StatutoryReturnSlot item);
}
