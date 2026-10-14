package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.List;

/** A rule a sweep manifest must pass. Check returns its problems, or none. */
public interface SweepManifestRule {
    List<String> check(SweepManifest item);
}
