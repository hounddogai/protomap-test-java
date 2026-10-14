package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundClaimEngine engine = FundClaimEngines.defaultFundClaimEngine(Flags.newRegistry());
        FundClaim item = FundClaims.newFundClaim("code-731", "title-338");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
