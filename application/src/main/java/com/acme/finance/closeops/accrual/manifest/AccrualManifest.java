package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a accrual manifest and its current status. */
public final class AccrualManifest {
    private final String code;
    private String title;
    private final double approvalLimit;
    private final int windowDays;
    private int createdAt;
    private int revision;
    private String label;
    private final int limit;
    private String timezone;
    private final double cost;
    private AccrualManifestStatus status;

    public AccrualManifest(
            String code,
            String title,
            double approvalLimit,
            int windowDays,
            int createdAt,
            int revision,
            String label,
            int limit,
            String timezone,
            double cost,
            AccrualManifestStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.revision = revision;
        this.label = label;
        this.limit = limit;
        this.timezone = timezone;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getCost() {
        return cost;
    }

    public AccrualManifestStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualManifestStatus status) {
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

    public boolean canMoveTo(AccrualManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AccrualManifestStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AccrualManifestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AccrualManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double netVolume() {
        return Math.round((double) revision * (double) limit * 100.0) / 100.0;
    }

    public AccrualManifest copy() {
        return new AccrualManifest(
                code,
                title,
                approvalLimit,
                windowDays,
                createdAt,
                revision,
                label,
                limit,
                timezone,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
