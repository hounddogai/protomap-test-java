package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("code-42", "label-366");
        ValidationScheduleView view = ValidationScheduleViews.toValidationScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationScheduleViews.toValidationScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
