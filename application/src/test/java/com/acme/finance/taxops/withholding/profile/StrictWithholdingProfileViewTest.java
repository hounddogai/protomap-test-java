package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictWithholdingProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("code-256", "name-475");
        StrictWithholdingProfileView view = StrictWithholdingProfileViews.toStrictWithholdingProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictWithholdingProfileViews.toStrictWithholdingProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
