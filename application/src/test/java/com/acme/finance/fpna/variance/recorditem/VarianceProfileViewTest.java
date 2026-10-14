package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceProfile item = VarianceProfiles.newVarianceProfile("code-38", "name-967");
        VarianceProfileView view = VarianceProfileViews.toVarianceProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceProfileViews.toVarianceProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
