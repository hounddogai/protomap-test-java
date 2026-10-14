package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;

/** A rule a rolling nexus mapping must pass. Check returns its problems, or none. */
public interface RollingNexusMappingRule {
    List<String> check(RollingNexusMapping item);
}
