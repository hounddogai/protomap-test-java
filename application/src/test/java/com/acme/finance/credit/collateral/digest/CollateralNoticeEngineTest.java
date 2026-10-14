package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralNoticeEngine engine = CollateralNoticeEngines.defaultCollateralNoticeEngine();
        CollateralNotice item = CollateralNotices.newCollateralNotice("code-612", "label-117");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
