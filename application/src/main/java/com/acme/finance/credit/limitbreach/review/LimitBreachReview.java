package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;

/** A limit breach review as the limit breach team keeps it. */
public final class LimitBreachReview {
    private final String code;
    private final String label;
    private String channel;
    private final int quantity;
    private double floorValue;
    private String entityCode;
    private final String counterparty;
    private final int batchSize;
    private LimitBreachReviewStatus status;

    public LimitBreachReview(
            String code,
            String label,
            String channel,
            int quantity,
            double floorValue,
            String entityCode,
            String counterparty,
            int batchSize,
            LimitBreachReviewStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public LimitBreachReviewStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachReviewStatus status) {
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

    public boolean canMoveTo(LimitBreachReviewStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == LimitBreachReviewStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(floorValue * (double) quantity * 100.0) / 100.0;
    }

    public LimitBreachReview copy() {
        return new LimitBreachReview(
                code,
                label,
                channel,
                quantity,
                floorValue,
                entityCode,
                counterparty,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
