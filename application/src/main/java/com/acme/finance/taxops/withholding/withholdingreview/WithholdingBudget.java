package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.text.Text;

/** The record of a withholding budget and its current status. */
public final class WithholdingBudget {
    private final String code;
    private final String title;
    private final String ownerId;
    private final boolean archived;
    private final double floorValue;
    private final String segment;
    private final int quantity;
    private WithholdingBudgetStatus status;

    public WithholdingBudget(
            String code,
            String title,
            String ownerId,
            boolean archived,
            double floorValue,
            String segment,
            int quantity,
            WithholdingBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.archived = archived;
        this.floorValue = floorValue;
        this.segment = segment;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public WithholdingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingBudgetStatus status) {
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

    public boolean canMoveTo(WithholdingBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == WithholdingBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round(((double) quantity - floorValue) * 100.0) / 100.0;
    }

    public WithholdingBudget copy() {
        return new WithholdingBudget(code, title, ownerId, archived, floorValue, segment, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
