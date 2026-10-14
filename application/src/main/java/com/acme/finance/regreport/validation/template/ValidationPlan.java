package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;

/** One validation plan, with what the planners need to act on it. */
public final class ValidationPlan {
    private final String code;
    private final String name;
    private final String phone;
    private final String description;
    private final String costCenter;
    private final String channel;
    private final double score;
    private ValidationPlanStatus status;

    public ValidationPlan(
            String code,
            String name,
            String phone,
            String description,
            String costCenter,
            String channel,
            double score,
            ValidationPlanStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.costCenter = costCenter;
        this.channel = channel;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public ValidationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationPlanStatus status) {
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

    public boolean canMoveTo(ValidationPlanStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ValidationPlanStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ValidationPlanStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ValidationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public ValidationPlan copy() {
        return new ValidationPlan(code, name, phone, description, costCenter, channel, score, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
