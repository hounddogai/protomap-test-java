package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AttestationScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("code-891", "label-429");
        AttestationScheduleView view = AttestationScheduleViews.toAttestationScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AttestationScheduleViews.toAttestationScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
