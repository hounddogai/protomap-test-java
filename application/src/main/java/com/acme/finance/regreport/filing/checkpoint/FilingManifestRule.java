package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;

/** A rule a filing manifest must pass. Check returns its problems, or none. */
public interface FilingManifestRule {
    List<String> check(FilingManifest item);
}
