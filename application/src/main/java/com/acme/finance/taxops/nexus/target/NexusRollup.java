package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;

/** A nexus rollup. Its code is unique within a tenant. */
public final class NexusRollup {
    private final String code;
    private final String label;
    private final double score;
    private final String description;
    private final double discount;
    private final boolean approved;
    private NexusRollupStatus status;

    public NexusRollup(
            String code,
            String label,
            double score,
            String description,
            double discount,
            boolean approved,
            NexusRollupStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.description = description;
        this.discount = discount;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public String getDescription() {
        return description;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isApproved() {
        return approved;
    }

    public NexusRollupStatus getStatus() {
        return status;
    }

    public void setStatus(NexusRollupStatus status) {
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

    public boolean canMoveTo(NexusRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NexusRollupStatus.WARMING || next == NexusRollupStatus.STOPPED;
            }
            case WARMING -> {
                return next == NexusRollupStatus.READY || next == NexusRollupStatus.STOPPED;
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
                return next == NexusRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NexusRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((discount - score) * 100.0) / 100.0;
    }

    public NexusRollup copy() {
        return new NexusRollup(code, label, score, description, discount, approved, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
