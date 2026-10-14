package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;

/** One weighted credit line plan, with what the planners need to act on it. */
public final class WeightedCreditLinePlan {
    private final String code;
    private final String label;
    private final double cost;
    private final int capacity;
    private int updatedAt;
    private final double margin;
    private final int windowDays;
    private final String locale;
    private final double score;
    private WeightedCreditLinePlanStatus status;

    public WeightedCreditLinePlan(
            String code,
            String label,
            double cost,
            int capacity,
            int updatedAt,
            double margin,
            int windowDays,
            String locale,
            double score,
            WeightedCreditLinePlanStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.capacity = capacity;
        this.updatedAt = updatedAt;
        this.margin = margin;
        this.windowDays = windowDays;
        this.locale = locale;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMargin() {
        return margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLocale() {
        return locale;
    }

    public double getScore() {
        return score;
    }

    public WeightedCreditLinePlanStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCreditLinePlanStatus status) {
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

    public boolean canMoveTo(WeightedCreditLinePlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedCreditLinePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted credit line plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted credit line plan", code);
    }

    public double adjustedLoad() {
        return Math.round(((double) capacity + score) * 100.0) / 100.0;
    }

    public WeightedCreditLinePlan copy() {
        return new WeightedCreditLinePlan(
                code,
                label,
                cost,
                capacity,
                updatedAt,
                margin,
                windowDays,
                locale,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
