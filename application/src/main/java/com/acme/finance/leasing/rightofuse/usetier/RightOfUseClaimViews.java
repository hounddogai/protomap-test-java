package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseClaimViews {
    private RightOfUseClaimViews() {}

    public static RightOfUseClaimView toRightOfUseClaimView(RightOfUseClaim item) {
        return new RightOfUseClaimView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getGlAccount(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseClaimView> toRightOfUseClaimViews(List<RightOfUseClaim> items) {
        List<RightOfUseClaimView> views = new ArrayList<>();
        for (RightOfUseClaim item : items) {
            views.add(toRightOfUseClaimView(item));
        }
        return views;
    }

    public static double sumRightOfUseClaimView(RightOfUseClaimView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedRevision + parsedMinimum + (double) parsedAttempts;
    }
}
