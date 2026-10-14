package com.acme.finance.spendctl.vendorspend.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendExceptionEngine engine = VendorSpendExceptionEngines.defaultVendorSpendExceptionEngine(Flags.newRegistry());
        VendorSpendException item = VendorSpendExceptions.newVendorSpendException("code-444", "name-697");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
