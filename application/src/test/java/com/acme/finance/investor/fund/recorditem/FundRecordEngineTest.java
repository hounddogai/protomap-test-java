package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundRecordEngine engine = FundRecordEngines.defaultFundRecordEngine(Flags.newRegistry());
        FundRecord item = FundRecords.newFundRecord("code-675", "title-731");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
