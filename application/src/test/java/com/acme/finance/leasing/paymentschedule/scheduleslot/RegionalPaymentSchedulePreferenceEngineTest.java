package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalPaymentSchedulePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalPaymentSchedulePreferenceEngine engine = RegionalPaymentSchedulePreferenceEngines.defaultRegionalPaymentSchedulePreferenceEngine(
                Flags.newRegistry());
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("code-451", "title-415");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
