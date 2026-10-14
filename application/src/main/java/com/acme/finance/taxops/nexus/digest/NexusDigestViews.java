package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusDigestViews {
    private NexusDigestViews() {}

    public static NexusDigestView toNexusDigestView(NexusDigest item) {
        return new NexusDigestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusDigestView> toNexusDigestViews(List<NexusDigest> items) {
        List<NexusDigestView> views = new ArrayList<>();
        for (NexusDigest item : items) {
            views.add(toNexusDigestView(item));
        }
        return views;
    }

    public static double sumNexusDigestView(NexusDigestView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedTaxRate + (double) parsedSequence + (double) parsedEndsAt;
    }
}
