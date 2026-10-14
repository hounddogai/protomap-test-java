package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;

/** One default limit breach quota, with what the planners need to act on it. */
public final class DefaultLimitBreachQuota {
    private final String code;
    private final String title;
    private final double score;
    private double interestRate;
    private final int quantity;
    private final double ceiling;
    private final int durationMinutes;
    private int startsAt;
    private String description;
    private DefaultLimitBreachQuotaStatus status;

    public DefaultLimitBreachQuota(
            String code,
            String title,
            double score,
            double interestRate,
            int quantity,
            double ceiling,
            int durationMinutes,
            int startsAt,
            String description,
            DefaultLimitBreachQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.interestRate = interestRate;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.durationMinutes = durationMinutes;
        this.startsAt = startsAt;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DefaultLimitBreachQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultLimitBreachQuotaStatus status) {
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

    public boolean canMoveTo(DefaultLimitBreachQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == DefaultLimitBreachQuotaStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == DefaultLimitBreachQuotaStatus.COMPLETED || next == DefaultLimitBreachQuotaStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == DefaultLimitBreachQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultLimitBreachQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default limit breach quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) quantity - ceiling) * 100.0) / 100.0;
    }

    public DefaultLimitBreachQuota copy() {
        return new DefaultLimitBreachQuota(
                code,
                title,
                score,
                interestRate,
                quantity,
                ceiling,
                durationMinutes,
                startsAt,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
