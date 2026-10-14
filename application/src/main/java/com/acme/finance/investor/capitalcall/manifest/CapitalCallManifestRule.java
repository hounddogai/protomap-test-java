package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;

/** A rule a capital call manifest must pass. Check returns its problems, or none. */
public interface CapitalCallManifestRule {
    List<String> check(CapitalCallManifest item);
}
