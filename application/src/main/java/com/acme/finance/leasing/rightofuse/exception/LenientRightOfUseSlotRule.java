package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;

/** A rule a lenient right of use slot must pass. Check returns its problems, or none. */
public interface LenientRightOfUseSlotRule {
    List<String> check(LenientRightOfUseSlot item);
}
