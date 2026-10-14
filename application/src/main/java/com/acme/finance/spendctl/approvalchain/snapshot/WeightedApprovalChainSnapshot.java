package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.text.Text;

/** One weighted approval chain snapshot, with what the planners need to act on it. */
public final class WeightedApprovalChainSnapshot {
    private String code;
    private String name;
    private final String unit;
    private int createdAt;
    private final int bookingDate;
    private final int expiresAt;
    private String reviewer;
    private final String entityCode;
    private int version;
    private WeightedApprovalChainSnapshotStatus status;

    public WeightedApprovalChainSnapshot(
            String code,
            String name,
            String unit,
            int createdAt,
            int bookingDate,
            int expiresAt,
            String reviewer,
            String entityCode,
            int version,
            WeightedApprovalChainSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.createdAt = createdAt;
        this.bookingDate = bookingDate;
        this.expiresAt = expiresAt;
        this.reviewer = reviewer;
        this.entityCode = entityCode;
        this.version = version;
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

    public String getUnit() {
        return unit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public WeightedApprovalChainSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedApprovalChainSnapshotStatus status) {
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

    public boolean canMoveTo(WeightedApprovalChainSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WeightedApprovalChainSnapshotStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == WeightedApprovalChainSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WeightedApprovalChainSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted approval chain snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "weighted approval chain snapshot", code);
    }

    public double weightedTotal() {
        return Math.round(((double) createdAt + (double) bookingDate) * 100.0) / 100.0;
    }

    public WeightedApprovalChainSnapshot copy() {
        return new WeightedApprovalChainSnapshot(
                code,
                name,
                unit,
                createdAt,
                bookingDate,
                expiresAt,
                reviewer,
                entityCode,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
