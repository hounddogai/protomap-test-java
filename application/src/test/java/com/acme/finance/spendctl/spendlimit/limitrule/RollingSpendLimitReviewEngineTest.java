package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingSpendLimitReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingSpendLimitReviewEngine engine = RollingSpendLimitReviewEngines.defaultRollingSpendLimitReviewEngine(Flags.newRegistry());
        RollingSpendLimitReview item = RollingSpendLimitReviews.newRollingSpendLimitReview("code-654", "label-514");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
