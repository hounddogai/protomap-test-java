package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverRequestEngine engine = DriverRequestEngines.defaultDriverRequestEngine(Flags.newRegistry());
        DriverRequest item = DriverRequests.newDriverRequest("code-177", "label-425");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
