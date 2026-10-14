package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.text.Text;

/** One payment schedule target, with what the planners need to act on it. */
public final class PaymentScheduleTarget {
    private final String code;
    private final String label;
    private int startsAt;
    private final double cost;
    private final double exposure;
    private final String segment;
    private final boolean approved;
    private PaymentScheduleTargetStatus status;

    public PaymentScheduleTarget(
            String code,
            String label,
            int startsAt,
            double cost,
            double exposure,
            String segment,
            boolean approved,
            PaymentScheduleTargetStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.cost = cost;
        this.exposure = exposure;
        this.segment = segment;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCost() {
        return cost;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isApproved() {
        return approved;
    }

    public PaymentScheduleTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleTargetStatus status) {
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

    public boolean canMoveTo(PaymentScheduleTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PaymentScheduleTargetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PaymentScheduleTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round((cost - exposure) * 100.0) / 100.0;
    }

    public PaymentScheduleTarget copy() {
        return new PaymentScheduleTarget(code, label, startsAt, cost, exposure, segment, approved, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
