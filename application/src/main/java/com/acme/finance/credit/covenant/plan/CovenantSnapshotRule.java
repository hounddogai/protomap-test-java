package com.acme.finance.credit.covenant.plan;

import java.util.List;

/** A rule a covenant snapshot must pass. Check returns its problems, or none. */
public interface CovenantSnapshotRule {
    List<String> check(CovenantSnapshot item);
}
