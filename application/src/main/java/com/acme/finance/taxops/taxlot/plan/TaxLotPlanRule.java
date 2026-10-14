package com.acme.finance.taxops.taxlot.plan;

import java.util.List;

/** A rule a tax lot plan must pass. Check returns its problems, or none. */
public interface TaxLotPlanRule {
    List<String> check(TaxLotPlan item);
}
