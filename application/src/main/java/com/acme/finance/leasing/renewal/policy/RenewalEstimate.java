package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.text.Text;

/** A renewal estimate as the renewal team keeps it. */
public final class RenewalEstimate {
    private final String code;
    private final String name;
    private final String timezone;
    private final boolean active;
    private int revision;
    private final int tenorDays;
    private final String title;
    private RenewalEstimateStatus status;

    public RenewalEstimate(
            String code,
            String name,
            String timezone,
            boolean active,
            int revision,
            int tenorDays,
            String title,
            RenewalEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.active = active;
        this.revision = revision;
        this.tenorDays = tenorDays;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isActive() {
        return active;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTitle() {
        return title;
    }

    public RenewalEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalEstimateStatus status) {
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

    public boolean canMoveTo(RenewalEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RenewalEstimateStatus.STOPPED;
            }
            case WARMING -> {
                return next == RenewalEstimateStatus.READY || next == RenewalEstimateStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RenewalEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RenewalEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) revision - (double) tenorDays) * 100.0) / 100.0;
    }

    public RenewalEstimate copy() {
        return new RenewalEstimate(code, name, timezone, active, revision, tenorDays, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
