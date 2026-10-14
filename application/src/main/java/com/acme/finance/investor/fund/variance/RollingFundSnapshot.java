package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling fund snapshot as the fund team keeps it. */
public final class RollingFundSnapshot {
    private String code;
    private String name;
    private final Map<String, String> attributes;
    private final double margin;
    private final String category;
    private RollingFundSnapshotStatus status;

    public RollingFundSnapshot(
            String code,
            String name,
            Map<String, String> attributes,
            double margin,
            String category,
            RollingFundSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.margin = margin;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMargin() {
        return margin;
    }

    public String getCategory() {
        return category;
    }

    public RollingFundSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFundSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingFundSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RollingFundSnapshotStatus.COMPLETED || next == RollingFundSnapshotStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingFundSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling fund snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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

    public double measuredValue() {
        return margin;
    }

    public RollingFundSnapshot copy() {
        return new RollingFundSnapshot(code, name, attributes, margin, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
