package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule batch and its current status. */
public final class PaymentScheduleBatch {
    private String code;
    private String name;
    private final String category;
    private int startsAt;
    private final double ceiling;
    private String unit;
    private final double score;
    private final double budget;
    private final String notes;
    private final double maximum;
    private final double principal;
    private PaymentScheduleBatchStatus status;

    public PaymentScheduleBatch(
            String code,
            String name,
            String category,
            int startsAt,
            double ceiling,
            String unit,
            double score,
            double budget,
            String notes,
            double maximum,
            double principal,
            PaymentScheduleBatchStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.startsAt = startsAt;
        this.ceiling = ceiling;
        this.unit = unit;
        this.score = score;
        this.budget = budget;
        this.notes = notes;
        this.maximum = maximum;
        this.principal = principal;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getScore() {
        return score;
    }

    public double getBudget() {
        return budget;
    }

    public String getNotes() {
        return notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getPrincipal() {
        return principal;
    }

    public PaymentScheduleBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleBatchStatus status) {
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

    public boolean canMoveTo(PaymentScheduleBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PaymentScheduleBatchStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PaymentScheduleBatchStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round((maximum - principal) * 100.0) / 100.0;
    }

    public PaymentScheduleBatch copy() {
        return new PaymentScheduleBatch(
                code,
                name,
                category,
                startsAt,
                ceiling,
                unit,
                score,
                budget,
                notes,
                maximum,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
