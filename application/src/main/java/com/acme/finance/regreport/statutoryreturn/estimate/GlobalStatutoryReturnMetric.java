package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.text.Text;

/** A global statutory return metric. Its code is unique within a tenant. */
public final class GlobalStatutoryReturnMetric {
    private final String code;
    private String label;
    private String segment;
    private final boolean pinned;
    private final int retries;
    private final String name;
    private int expiresAt;
    private int revision;
    private final String description;
    private final String country;
    private GlobalStatutoryReturnMetricStatus status;

    public GlobalStatutoryReturnMetric(
            String code,
            String label,
            String segment,
            boolean pinned,
            int retries,
            String name,
            int expiresAt,
            int revision,
            String description,
            String country,
            GlobalStatutoryReturnMetricStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.pinned = pinned;
        this.retries = retries;
        this.name = name;
        this.expiresAt = expiresAt;
        this.revision = revision;
        this.description = description;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRetries() {
        return retries;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public String getCountry() {
        return country;
    }

    public GlobalStatutoryReturnMetricStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalStatutoryReturnMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalStatutoryReturnMetricStatus next) {
        switch (status) {
            case IDLE -> {
                return next == GlobalStatutoryReturnMetricStatus.READY || next == GlobalStatutoryReturnMetricStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == GlobalStatutoryReturnMetricStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalStatutoryReturnMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global statutory return metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) retries - (double) expiresAt) * 100.0) / 100.0;
    }

    public GlobalStatutoryReturnMetric copy() {
        return new GlobalStatutoryReturnMetric(
                code,
                label,
                segment,
                pinned,
                retries,
                name,
                expiresAt,
                revision,
                description,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
