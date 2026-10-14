package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractCheckpoint item = ContractCheckpoints.newContractCheckpoint("code-964", "label-194");
        ContractCheckpointView view = ContractCheckpointViews.toContractCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractCheckpointViews.toContractCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
