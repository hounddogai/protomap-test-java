package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;

/** A rule a default statutory return slot must pass. Check returns its problems, or none. */
public interface DefaultStatutoryReturnSlotRule {
    List<String> check(DefaultStatutoryReturnSlot item);
}
