package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.text.Text;

/** A accrual milestone as the accrual team keeps it. */
public final class AccrualMilestone {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final int graceDays;
    private final double score;
    private final String segment;
    private final String costCenter;
    private final double cost;
    private final double minimum;
    private final int sequence;
    private AccrualMilestoneStatus status;

    public AccrualMilestone(
            String code,
            String label,
            String contactEmail,
            int graceDays,
            double score,
            String segment,
            String costCenter,
            double cost,
            double minimum,
            int sequence,
            AccrualMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.graceDays = graceDays;
        this.score = score;
        this.segment = segment;
        this.costCenter = costCenter;
        this.cost = cost;
        this.minimum = minimum;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getScore() {
        return score;
    }

    public String getSegment() {
        return segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCost() {
        return cost;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getSequence() {
        return sequence;
    }

    public AccrualMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualMilestoneStatus status) {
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

    public boolean canMoveTo(AccrualMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AccrualMilestoneStatus.GRANTED;
            }
            case GRANTED -> {
                return next == AccrualMilestoneStatus.REVOKED || next == AccrualMilestoneStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AccrualMilestoneStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AccrualMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round((minimum - cost) * 100.0) / 100.0;
    }

    public AccrualMilestone copy() {
        return new AccrualMilestone(
                code,
                label,
                contactEmail,
                graceDays,
                score,
                segment,
                costCenter,
                cost,
                minimum,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
