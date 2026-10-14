package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;

/** A rule a legacy covenant target must pass. Check returns its problems, or none. */
public interface LegacyCovenantTargetRule {
    List<String> check(LegacyCovenantTarget item);
}
