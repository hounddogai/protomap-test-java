package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;

/** A rule a batched right of use draft must pass. Check returns its problems, or none. */
public interface BatchedRightOfUseDraftRule {
    List<String> check(BatchedRightOfUseDraft item);
}
