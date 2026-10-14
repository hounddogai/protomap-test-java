package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalTaxLotAllocationViews {
    private RegionalTaxLotAllocationViews() {}

    public static RegionalTaxLotAllocationView toRegionalTaxLotAllocationView(RegionalTaxLotAllocation item) {
        return new RegionalTaxLotAllocationView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getDurationMinutes()),
                item.getPhone(),
                Text.truncate(item.getChecksum(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalTaxLotAllocationView> toRegionalTaxLotAllocationViews(List<RegionalTaxLotAllocation> items) {
        List<RegionalTaxLotAllocationView> views = new ArrayList<>();
        for (RegionalTaxLotAllocation item : items) {
            views.add(toRegionalTaxLotAllocationView(item));
        }
        return views;
    }

    public static double sumRegionalTaxLotAllocationView(RegionalTaxLotAllocationView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedEndsAt + parsedFxRate + (double) parsedDurationMinutes;
    }
}
