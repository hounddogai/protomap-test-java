package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a cash position reservation and its current status. */
public final class CashPositionReservation {
    private String code;
    private String title;
    private String costCenter;
    private double approvalLimit;
    private final int quantity;
    private CashPositionReservationStatus status;

    public CashPositionReservation(
            String code,
            String title,
            String costCenter,
            double approvalLimit,
            int quantity,
            CashPositionReservationStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.approvalLimit = approvalLimit;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getQuantity() {
        return quantity;
    }

    public CashPositionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CashPositionReservationStatus.SUSPENDED || next == CashPositionReservationStatus.CLOSED;
            }
            case PENDING -> {
                return next == CashPositionReservationStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) quantity - approvalLimit) * 100.0) / 100.0;
    }

    public CashPositionReservation copy() {
        return new CashPositionReservation(code, title, costCenter, approvalLimit, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
