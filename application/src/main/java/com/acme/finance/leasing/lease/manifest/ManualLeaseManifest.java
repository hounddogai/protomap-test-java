package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.text.Text;

/** A manual lease manifest. Its code is unique within a tenant. */
public final class ManualLeaseManifest {
    private final String code;
    private final String label;
    private final double rate;
    private final double ratio;
    private final int windowDays;
    private final boolean active;
    private final String segment;
    private final int batchSize;
    private final String category;
    private final boolean pinned;
    private ManualLeaseManifestStatus status;

    public ManualLeaseManifest(
            String code,
            String label,
            double rate,
            double ratio,
            int windowDays,
            boolean active,
            String segment,
            int batchSize,
            String category,
            boolean pinned,
            ManualLeaseManifestStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.active = active;
        this.segment = segment;
        this.batchSize = batchSize;
        this.category = category;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public double getRatio() {
        return ratio;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isActive() {
        return active;
    }

    public String getSegment() {
        return segment;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ManualLeaseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLeaseManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualLeaseManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ManualLeaseManifestStatus.ACTIVE || next == ManualLeaseManifestStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualLeaseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual lease manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((ratio + rate) * 100.0) / 100.0;
    }

    public ManualLeaseManifest copy() {
        return new ManualLeaseManifest(
                code,
                label,
                rate,
                ratio,
                windowDays,
                active,
                segment,
                batchSize,
                category,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
