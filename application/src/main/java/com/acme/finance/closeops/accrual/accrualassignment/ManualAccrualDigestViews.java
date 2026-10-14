package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualAccrualDigestViews {
    private ManualAccrualDigestViews() {}

    public static ManualAccrualDigestView toManualAccrualDigestView(ManualAccrualDigest item) {
        return new ManualAccrualDigestView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getReviewer(), 64),
                Integer.toString(item.getLimit()),
                item.getDescription(),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualAccrualDigestView> toManualAccrualDigestViews(List<ManualAccrualDigest> items) {
        List<ManualAccrualDigestView> views = new ArrayList<>();
        for (ManualAccrualDigest item : items) {
            views.add(toManualAccrualDigestView(item));
        }
        return views;
    }

    public static double sumManualAccrualDigestView(ManualAccrualDigestView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedRetries + (double) parsedLimit;
    }
}
