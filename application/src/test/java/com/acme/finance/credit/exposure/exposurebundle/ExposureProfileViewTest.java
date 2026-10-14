package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureProfile item = ExposureProfiles.newExposureProfile("code-404", "name-328");
        ExposureProfileView view = ExposureProfileViews.toExposureProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureProfileViews.toExposureProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
