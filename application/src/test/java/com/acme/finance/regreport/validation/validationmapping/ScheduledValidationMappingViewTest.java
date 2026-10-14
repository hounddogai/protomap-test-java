package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledValidationMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("code-259", "label-468");
        ScheduledValidationMappingView view = ScheduledValidationMappingViews.toScheduledValidationMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledValidationMappingViews.toScheduledValidationMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
