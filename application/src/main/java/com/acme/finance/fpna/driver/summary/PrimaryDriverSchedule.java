package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.text.Text;

/** One primary driver schedule, with what the planners need to act on it. */
public final class PrimaryDriverSchedule {
    private final String code;
    private final String label;
    private final String entityCode;
    private final double weight;
    private final double discount;
    private final double approvalLimit;
    private final String category;
    private final String channel;
    private final double score;
    private final String country;
    private PrimaryDriverScheduleStatus status;

    public PrimaryDriverSchedule(
            String code,
            String label,
            String entityCode,
            double weight,
            double discount,
            double approvalLimit,
            String category,
            String channel,
            double score,
            String country,
            PrimaryDriverScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.weight = weight;
        this.discount = discount;
        this.approvalLimit = approvalLimit;
        this.category = category;
        this.channel = channel;
        this.score = score;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getWeight() {
        return weight;
    }

    public double getDiscount() {
        return discount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCategory() {
        return category;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public String getCountry() {
        return country;
    }

    public PrimaryDriverScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryDriverScheduleStatus status) {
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

    public boolean canMoveTo(PrimaryDriverScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PrimaryDriverScheduleStatus.REJECTED || next == PrimaryDriverScheduleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryDriverScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary driver schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary driver schedule", code);
    }

    public double netLoad() {
        return Math.round((score + approvalLimit) * 100.0) / 100.0;
    }

    public PrimaryDriverSchedule copy() {
        return new PrimaryDriverSchedule(
                code,
                label,
                entityCode,
                weight,
                discount,
                approvalLimit,
                category,
                channel,
                score,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
