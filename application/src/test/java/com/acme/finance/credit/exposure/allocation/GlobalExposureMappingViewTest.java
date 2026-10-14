package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalExposureMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("code-179", "name-667");
        GlobalExposureMappingView view = GlobalExposureMappingViews.toGlobalExposureMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalExposureMappingViews.toGlobalExposureMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
