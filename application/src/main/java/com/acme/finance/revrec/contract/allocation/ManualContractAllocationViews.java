package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualContractAllocationViews {
    private ManualContractAllocationViews() {}

    public static ManualContractAllocationView toManualContractAllocationView(ManualContractAllocation item) {
        return new ManualContractAllocationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                item.getChannel(),
                Integer.toString(item.getWindowDays()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualContractAllocationView> toManualContractAllocationViews(List<ManualContractAllocation> items) {
        List<ManualContractAllocationView> views = new ArrayList<>();
        for (ManualContractAllocation item : items) {
            views.add(toManualContractAllocationView(item));
        }
        return views;
    }

    public static double sumManualContractAllocationView(ManualContractAllocationView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedTenorDays + (double) parsedWindowDays + parsedExposure;
    }
}
