package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientAccrualDigestViews {
    private LenientAccrualDigestViews() {}

    public static LenientAccrualDigestView toLenientAccrualDigestView(LenientAccrualDigest item) {
        return new LenientAccrualDigestView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getRegion(),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientAccrualDigestView> toLenientAccrualDigestViews(List<LenientAccrualDigest> items) {
        List<LenientAccrualDigestView> views = new ArrayList<>();
        for (LenientAccrualDigest item : items) {
            views.add(toLenientAccrualDigestView(item));
        }
        return views;
    }

    public static double sumLenientAccrualDigestView(LenientAccrualDigestView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedEndsAt + (double) parsedSequence + parsedMinimum;
    }
}
