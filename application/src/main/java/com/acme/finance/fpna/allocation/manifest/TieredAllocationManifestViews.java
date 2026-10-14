package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredAllocationManifestViews {
    private TieredAllocationManifestViews() {}

    public static TieredAllocationManifestView toTieredAllocationManifestView(TieredAllocationManifest item) {
        return new TieredAllocationManifestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredAllocationManifestView> toTieredAllocationManifestViews(List<TieredAllocationManifest> items) {
        List<TieredAllocationManifestView> views = new ArrayList<>();
        for (TieredAllocationManifest item : items) {
            views.add(toTieredAllocationManifestView(item));
        }
        return views;
    }

    public static double sumTieredAllocationManifestView(TieredAllocationManifestView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedRevision + (double) parsedCapacity;
    }
}
