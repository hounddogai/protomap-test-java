package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedProvisionForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("code-149", "label-764");
        BatchedProvisionForecastView view = BatchedProvisionForecastViews.toBatchedProvisionForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedProvisionForecastViews.toBatchedProvisionForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
