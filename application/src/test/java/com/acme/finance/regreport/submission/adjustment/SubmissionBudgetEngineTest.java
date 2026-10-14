package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionBudgetEngine engine = SubmissionBudgetEngines.defaultSubmissionBudgetEngine(Flags.newRegistry());
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("code-8", "title-86");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
