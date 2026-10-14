package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("code-583", "title-559");
        WeightedCreditLineManifestView view = WeightedCreditLineManifestViews.toWeightedCreditLineManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedCreditLineManifestViews.toWeightedCreditLineManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
