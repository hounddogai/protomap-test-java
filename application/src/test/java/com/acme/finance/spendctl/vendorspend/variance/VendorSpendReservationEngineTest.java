package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendReservationEngine engine = VendorSpendReservationEngines.defaultVendorSpendReservationEngine(Flags.newRegistry());
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("code-453", "label-308");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
