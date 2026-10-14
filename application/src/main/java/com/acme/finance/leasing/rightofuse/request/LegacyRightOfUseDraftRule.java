package com.acme.finance.leasing.rightofuse.request;

import java.util.List;

/** A rule a legacy right of use draft must pass. Check returns its problems, or none. */
public interface LegacyRightOfUseDraftRule {
    List<String> check(LegacyRightOfUseDraft item);
}
