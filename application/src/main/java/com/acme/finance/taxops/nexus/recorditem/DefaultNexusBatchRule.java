package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;

/** A rule a default nexus batch must pass. Check returns its problems, or none. */
public interface DefaultNexusBatchRule {
    List<String> check(DefaultNexusBatch item);
}
