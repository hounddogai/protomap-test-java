package com.acme.finance.credit.covenant.cycle;

import java.util.List;

/** A rule a covenant manifest must pass. Check returns its problems, or none. */
public interface CovenantManifestRule {
    List<String> check(CovenantManifest item);
}
