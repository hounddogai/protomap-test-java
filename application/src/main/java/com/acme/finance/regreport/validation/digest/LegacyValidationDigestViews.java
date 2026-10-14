package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyValidationDigestViews {
    private LegacyValidationDigestViews() {}

    public static LegacyValidationDigestView toLegacyValidationDigestView(LegacyValidationDigest item) {
        return new LegacyValidationDigestView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getLimit()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyValidationDigestView> toLegacyValidationDigestViews(List<LegacyValidationDigest> items) {
        List<LegacyValidationDigestView> views = new ArrayList<>();
        for (LegacyValidationDigest item : items) {
            views.add(toLegacyValidationDigestView(item));
        }
        return views;
    }

    public static double sumLegacyValidationDigestView(LegacyValidationDigestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedApprovalLimit + (double) parsedLimit + parsedMargin;
    }
}
