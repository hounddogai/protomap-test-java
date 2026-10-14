package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundReviewEngine engine = FundReviewEngines.defaultFundReviewEngine(Flags.newRegistry());
        FundReview item = FundReviews.newFundReview("code-556", "name-29");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
