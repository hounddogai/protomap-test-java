package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;

/** A rule a primary right of use manifest must pass. Check returns its problems, or none. */
public interface PrimaryRightOfUseManifestRule {
    List<String> check(PrimaryRightOfUseManifest item);
}
