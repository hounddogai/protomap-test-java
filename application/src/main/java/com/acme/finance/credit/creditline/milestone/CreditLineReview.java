package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;

/** A credit line review. Its code is unique within a tenant. */
public final class CreditLineReview {
    private final String code;
    private final String name;
    private final int quantity;
    private final int limit;
    private final double minimum;
    private int startsAt;
    private final String entityCode;
    private CreditLineReviewStatus status;

    public CreditLineReview(
            String code,
            String name,
            int quantity,
            int limit,
            double minimum,
            int startsAt,
            String entityCode,
            CreditLineReviewStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.limit = limit;
        this.minimum = minimum;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getLimit() {
        return limit;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public CreditLineReviewStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineReviewStatus status) {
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

    public boolean canMoveTo(CreditLineReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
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
                return next == CreditLineReviewStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) quantity - (double) limit) * 100.0) / 100.0;
    }

    public CreditLineReview copy() {
        return new CreditLineReview(code, name, quantity, limit, minimum, startsAt, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
