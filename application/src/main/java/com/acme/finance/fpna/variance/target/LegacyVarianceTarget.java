package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.text.Text;

/** The record of a legacy variance target and its current status. */
public final class LegacyVarianceTarget {
    private String code;
    private final String name;
    private String reviewer;
    private final int sequence;
    private String costCenter;
    private LegacyVarianceTargetStatus status;

    public LegacyVarianceTarget(
            String code,
            String name,
            String reviewer,
            int sequence,
            String costCenter,
            LegacyVarianceTargetStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.sequence = sequence;
        this.costCenter = costCenter;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public LegacyVarianceTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyVarianceTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyVarianceTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyVarianceTargetStatus.REVOKED || next == LegacyVarianceTargetStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LegacyVarianceTargetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LegacyVarianceTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyVarianceTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy variance target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public LegacyVarianceTarget copy() {
        return new LegacyVarianceTarget(code, name, reviewer, sequence, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
