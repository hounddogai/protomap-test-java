package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotMappingViews {
    private TaxLotMappingViews() {}

    public static TaxLotMappingView toTaxLotMappingView(TaxLotMapping item) {
        return new TaxLotMappingView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getSource(), 64),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getUpdatedAt()),
                item.getContactEmail(),
                item.getSegment(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotMappingView> toTaxLotMappingViews(List<TaxLotMapping> items) {
        List<TaxLotMappingView> views = new ArrayList<>();
        for (TaxLotMapping item : items) {
            views.add(toTaxLotMappingView(item));
        }
        return views;
    }

    public static double sumTaxLotMappingView(TaxLotMappingView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedCreatedAt + (double) parsedUpdatedAt + (double) parsedExpiresAt;
    }
}
