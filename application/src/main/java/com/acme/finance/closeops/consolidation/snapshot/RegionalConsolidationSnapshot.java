package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional consolidation snapshot as the consolidation team keeps it. */
public final class RegionalConsolidationSnapshot {
    private final String code;
    private final String name;
    private final double fxRate;
    private final double discount;
    private final double exposure;
    private final Map<String, String> attributes;
    private final double ratio;
    private final boolean visible;
    private RegionalConsolidationSnapshotStatus status;

    public RegionalConsolidationSnapshot(
            String code,
            String name,
            double fxRate,
            double discount,
            double exposure,
            Map<String, String> attributes,
            double ratio,
            boolean visible,
            RegionalConsolidationSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.discount = discount;
        this.exposure = exposure;
        this.attributes = attributes;
        this.ratio = ratio;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getExposure() {
        return exposure;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isVisible() {
        return visible;
    }

    public RegionalConsolidationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalConsolidationSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalConsolidationSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RegionalConsolidationSnapshotStatus.REJECTED;
            }
            case REJECTED -> {
                return next == RegionalConsolidationSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RegionalConsolidationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional consolidation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional consolidation snapshot", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netLoad() {
        return Math.round((ratio + discount) * 100.0) / 100.0;
    }

    public RegionalConsolidationSnapshot copy() {
        return new RegionalConsolidationSnapshot(
                code,
                name,
                fxRate,
                discount,
                exposure,
                attributes,
                ratio,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
