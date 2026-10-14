package com.acme.finance.taxops.nexus.bundle;

import java.util.List;

/** A rule a seasonal nexus request must pass. Check returns its problems, or none. */
public interface SeasonalNexusRequestRule {
    List<String> check(SeasonalNexusRequest item);
}
