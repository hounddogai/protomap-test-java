package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy tax lot segment as the tax lot team keeps it. */
public final class LegacyTaxLotSegment {
    private final String code;
    private final String title;
    private final double exposure;
    private final boolean visible;
    private final Map<String, String> attributes;
    private final double amount;
    private final String ownerId;
    private LegacyTaxLotSegmentStatus status;

    public LegacyTaxLotSegment(
            String code,
            String title,
            double exposure,
            boolean visible,
            Map<String, String> attributes,
            double amount,
            String ownerId,
            LegacyTaxLotSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.visible = visible;
        this.attributes = attributes;
        this.amount = amount;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isVisible() {
        return visible;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public LegacyTaxLotSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyTaxLotSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyTaxLotSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == LegacyTaxLotSegmentStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == LegacyTaxLotSegmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyTaxLotSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy tax lot segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy tax lot segment", code);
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

    public double effectiveVolume() {
        return Math.round((amount + exposure) * 100.0) / 100.0;
    }

    public LegacyTaxLotSegment copy() {
        return new LegacyTaxLotSegment(code, title, exposure, visible, attributes, amount, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
