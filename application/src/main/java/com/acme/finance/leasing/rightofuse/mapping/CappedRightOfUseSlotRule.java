package com.acme.finance.leasing.rightofuse.mapping;

import java.util.List;

/** A rule a capped right of use slot must pass. Check returns its problems, or none. */
public interface CappedRightOfUseSlotRule {
    List<String> check(CappedRightOfUseSlot item);
}
