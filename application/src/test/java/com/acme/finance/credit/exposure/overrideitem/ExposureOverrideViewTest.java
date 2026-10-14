package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureOverride item = ExposureOverrides.newExposureOverride("code-731", "name-124");
        ExposureOverrideView view = ExposureOverrideViews.toExposureOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureOverrideViews.toExposureOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
