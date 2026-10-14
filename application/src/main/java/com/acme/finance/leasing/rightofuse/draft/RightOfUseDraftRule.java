package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;

/** A rule a right of use draft must pass. Check returns its problems, or none. */
public interface RightOfUseDraftRule {
    List<String> check(RightOfUseDraft item);
}
