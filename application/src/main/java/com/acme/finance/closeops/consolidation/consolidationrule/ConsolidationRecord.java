package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;

/** A consolidation record as the consolidation team keeps it. */
public final class ConsolidationRecord {
    private final String code;
    private final String title;
    private int revision;
    private final double ratio;
    private final double ceiling;
    private final String ownerId;
    private final int limit;
    private final double floorValue;
    private ConsolidationRecordStatus status;

    public ConsolidationRecord(
            String code,
            String title,
            int revision,
            double ratio,
            double ceiling,
            String ownerId,
            int limit,
            double floorValue,
            ConsolidationRecordStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.ratio = ratio;
        this.ceiling = ceiling;
        this.ownerId = ownerId;
        this.limit = limit;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getLimit() {
        return limit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ConsolidationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationRecordStatus status) {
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

    public boolean canMoveTo(ConsolidationRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ConsolidationRecordStatus.REJECTED || next == ConsolidationRecordStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ConsolidationRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round((floorValue - (double) limit) * 100.0) / 100.0;
    }

    public ConsolidationRecord copy() {
        return new ConsolidationRecord(code, title, revision, ratio, ceiling, ownerId, limit, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
