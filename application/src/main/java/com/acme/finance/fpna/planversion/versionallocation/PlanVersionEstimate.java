package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;

/** One plan version estimate, with what the planners need to act on it. */
public final class PlanVersionEstimate {
    private final String code;
    private final String label;
    private final boolean approved;
    private final int attempts;
    private final String timezone;
    private final String phone;
    private final String channel;
    private final String costCenter;
    private final int valueDate;
    private PlanVersionEstimateStatus status;

    public PlanVersionEstimate(
            String code,
            String label,
            boolean approved,
            int attempts,
            String timezone,
            String phone,
            String channel,
            String costCenter,
            int valueDate,
            PlanVersionEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.attempts = attempts;
        this.timezone = timezone;
        this.phone = phone;
        this.channel = channel;
        this.costCenter = costCenter;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getPhone() {
        return phone;
    }

    public String getChannel() {
        return channel;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PlanVersionEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionEstimateStatus status) {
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

    public boolean canMoveTo(PlanVersionEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PlanVersionEstimateStatus.IN_REVIEW || next == PlanVersionEstimateStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == PlanVersionEstimateStatus.RESOLVED;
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
                return next == PlanVersionEstimateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round((double) attempts * (double) valueDate * 100.0) / 100.0;
    }

    public PlanVersionEstimate copy() {
        return new PlanVersionEstimate(
                code,
                label,
                approved,
                attempts,
                timezone,
                phone,
                channel,
                costCenter,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
