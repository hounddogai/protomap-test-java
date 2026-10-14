package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCapitalCallMappingViews {
    private ManualCapitalCallMappingViews() {}

    public static ManualCapitalCallMappingView toManualCapitalCallMappingView(ManualCapitalCallMapping item) {
        return new ManualCapitalCallMappingView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getLedgerCode(), 64),
                Text.truncate(item.getOwnerId(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCapitalCallMappingView> toManualCapitalCallMappingViews(List<ManualCapitalCallMapping> items) {
        List<ManualCapitalCallMappingView> views = new ArrayList<>();
        for (ManualCapitalCallMapping item : items) {
            views.add(toManualCapitalCallMappingView(item));
        }
        return views;
    }

    public static double sumManualCapitalCallMappingView(ManualCapitalCallMappingView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedBatchSize;
    }
}
