package com.acme.finance.taxops.nexus.threshold;

import java.util.List;

/** A rule a rolling nexus request must pass. Check returns its problems, or none. */
public interface RollingNexusRequestRule {
    List<String> check(RollingNexusRequest item);
}
