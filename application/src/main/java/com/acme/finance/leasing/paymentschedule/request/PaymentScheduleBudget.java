package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.text.Text;

/** One payment schedule budget, with what the planners need to act on it. */
public final class PaymentScheduleBudget {
    private final String code;
    private final String title;
    private final String entityCode;
    private final String segment;
    private int endsAt;
    private final double interestRate;
    private final String region;
    private final int quantity;
    private final String label;
    private int revision;
    private PaymentScheduleBudgetStatus status;

    public PaymentScheduleBudget(
            String code,
            String title,
            String entityCode,
            String segment,
            int endsAt,
            double interestRate,
            String region,
            int quantity,
            String label,
            int revision,
            PaymentScheduleBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.segment = segment;
        this.endsAt = endsAt;
        this.interestRate = interestRate;
        this.region = region;
        this.quantity = quantity;
        this.label = label;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getRegion() {
        return region;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public PaymentScheduleBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleBudgetStatus status) {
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

    public boolean canMoveTo(PaymentScheduleBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PaymentScheduleBudgetStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PaymentScheduleBudgetStatus.REJECTED || next == PaymentScheduleBudgetStatus.WITHDRAWN;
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

    public void moveTo(PaymentScheduleBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) revision - interestRate) * 100.0) / 100.0;
    }

    public PaymentScheduleBudget copy() {
        return new PaymentScheduleBudget(
                code,
                title,
                entityCode,
                segment,
                endsAt,
                interestRate,
                region,
                quantity,
                label,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
