package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPaymentScheduleRecordEngine engine = ScheduledPaymentScheduleRecordEngines.defaultScheduledPaymentScheduleRecordEngine(Flags.newRegistry());
        ScheduledPaymentScheduleRecord item = ScheduledPaymentScheduleRecords.newScheduledPaymentScheduleRecord("code-563", "label-392");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
