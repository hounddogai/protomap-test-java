package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCapitalCallMappingViews {
    private GlobalCapitalCallMappingViews() {}

    public static GlobalCapitalCallMappingView toGlobalCapitalCallMappingView(GlobalCapitalCallMapping item) {
        return new GlobalCapitalCallMappingView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getChecksum(), 120),
                item.getCategory(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCapitalCallMappingView> toGlobalCapitalCallMappingViews(List<GlobalCapitalCallMapping> items) {
        List<GlobalCapitalCallMappingView> views = new ArrayList<>();
        for (GlobalCapitalCallMapping item : items) {
            views.add(toGlobalCapitalCallMappingView(item));
        }
        return views;
    }

    public static double sumGlobalCapitalCallMappingView(GlobalCapitalCallMappingView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedCreatedAt + (double) parsedExpiresAt + (double) parsedUpdatedAt;
    }
}
