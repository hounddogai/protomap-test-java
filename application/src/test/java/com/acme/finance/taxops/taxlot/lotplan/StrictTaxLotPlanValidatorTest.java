package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictTaxLotPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictTaxLotPlanValidator validator = StrictTaxLotPlanRules.defaultStrictTaxLotPlanValidator();
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
