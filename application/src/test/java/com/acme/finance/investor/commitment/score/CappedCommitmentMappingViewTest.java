package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedCommitmentMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("code-507", "name-100");
        CappedCommitmentMappingView view = CappedCommitmentMappingViews.toCappedCommitmentMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedCommitmentMappingViews.toCappedCommitmentMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
