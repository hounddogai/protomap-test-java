package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureMapping item = ExposureMappings.newExposureMapping("code-460", "title-51");
        ExposureMappingView view = ExposureMappingViews.toExposureMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureMappingViews.toExposureMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
