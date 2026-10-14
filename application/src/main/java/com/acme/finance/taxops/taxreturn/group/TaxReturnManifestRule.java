package com.acme.finance.taxops.taxreturn.group;

import java.util.List;

/** A rule a tax return manifest must pass. Check returns its problems, or none. */
public interface TaxReturnManifestRule {
    List<String> check(TaxReturnManifest item);
}
