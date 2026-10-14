package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;

/** A rule a right of use manifest must pass. Check returns its problems, or none. */
public interface RightOfUseManifestRule {
    List<String> check(RightOfUseManifest item);
}
