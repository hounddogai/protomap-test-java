package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedCommitmentProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedCommitmentProfile item = WeightedCommitmentProfiles.newWeightedCommitmentProfile("code-874", "name-241");
        WeightedCommitmentProfileView view = WeightedCommitmentProfileViews.toWeightedCommitmentProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedCommitmentProfileViews.toWeightedCommitmentProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
