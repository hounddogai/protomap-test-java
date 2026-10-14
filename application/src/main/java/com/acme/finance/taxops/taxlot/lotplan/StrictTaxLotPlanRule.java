package com.acme.finance.taxops.taxlot.lotplan;

import java.util.List;

/** A rule a strict tax lot plan must pass. Check returns its problems, or none. */
public interface StrictTaxLotPlanRule {
    List<String> check(StrictTaxLotPlan item);
}
