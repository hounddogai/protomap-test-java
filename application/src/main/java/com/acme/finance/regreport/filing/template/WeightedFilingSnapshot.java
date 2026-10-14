package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;

/** One weighted filing snapshot, with what the planners need to act on it. */
public final class WeightedFilingSnapshot {
    private final String code;
    private final String title;
    private final boolean archived;
    private double cost;
    private final String locale;
    private final double approvalLimit;
    private String region;
    private final String phone;
    private WeightedFilingSnapshotStatus status;

    public WeightedFilingSnapshot(
            String code,
            String title,
            boolean archived,
            double cost,
            String locale,
            double approvalLimit,
            String region,
            String phone,
            WeightedFilingSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.cost = cost;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
        this.region = region;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getLocale() {
        return locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getPhone() {
        return phone;
    }

    public WeightedFilingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedFilingSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedFilingSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedFilingSnapshotStatus.DONE || next == WeightedFilingSnapshotStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedFilingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted filing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(approvalLimit * cost * 100.0) / 100.0;
    }

    public WeightedFilingSnapshot copy() {
        return new WeightedFilingSnapshot(code, title, archived, cost, locale, approvalLimit, region, phone, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
