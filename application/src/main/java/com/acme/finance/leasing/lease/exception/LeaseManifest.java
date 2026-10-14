package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;

/** The record of a lease manifest and its current status. */
public final class LeaseManifest {
    private final String code;
    private final String name;
    private final double weight;
    private final boolean archived;
    private final double discount;
    private final String summary;
    private final int batchSize;
    private final String reviewer;
    private LeaseManifestStatus status;

    public LeaseManifest(
            String code,
            String name,
            double weight,
            boolean archived,
            double discount,
            String summary,
            int batchSize,
            String reviewer,
            LeaseManifestStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.archived = archived;
        this.discount = discount;
        this.summary = summary;
        this.batchSize = batchSize;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSummary() {
        return summary;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LeaseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseManifestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LeaseManifestStatus.RESOLVED || next == LeaseManifestStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == LeaseManifestStatus.RESOLVED || next == LeaseManifestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveTotal() {
        return Math.round((weight + (double) batchSize) * 100.0) / 100.0;
    }

    public LeaseManifest copy() {
        return new LeaseManifest(code, name, weight, archived, discount, summary, batchSize, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
