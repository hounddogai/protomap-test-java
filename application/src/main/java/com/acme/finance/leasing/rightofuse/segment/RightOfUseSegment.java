package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.text.Text;

/** One right of use segment, with what the planners need to act on it. */
public final class RightOfUseSegment {
    private final String code;
    private final String label;
    private final int priority;
    private final int tenorDays;
    private final double weight;
    private final double amount;
    private final double cost;
    private final String entityCode;
    private int version;
    private RightOfUseSegmentStatus status;

    public RightOfUseSegment(
            String code,
            String label,
            int priority,
            int tenorDays,
            double weight,
            double amount,
            double cost,
            String entityCode,
            int version,
            RightOfUseSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.tenorDays = tenorDays;
        this.weight = weight;
        this.amount = amount;
        this.cost = cost;
        this.entityCode = entityCode;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getWeight() {
        return weight;
    }

    public double getAmount() {
        return amount;
    }

    public double getCost() {
        return cost;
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

    public RightOfUseSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseSegmentStatus status) {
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

    public boolean canMoveTo(RightOfUseSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RightOfUseSegmentStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RightOfUseSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round((double) priority * (double) version * 100.0) / 100.0;
    }

    public RightOfUseSegment copy() {
        return new RightOfUseSegment(
                code,
                label,
                priority,
                tenorDays,
                weight,
                amount,
                cost,
                entityCode,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
