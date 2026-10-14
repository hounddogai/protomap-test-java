package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;

/** A tiered amortization audit. Its code is unique within a tenant. */
public final class TieredAmortizationAudit {
    private String code;
    private String title;
    private final double interestRate;
    private int quantity;
    private double discount;
    private final boolean active;
    private TieredAmortizationAuditStatus status;

    public TieredAmortizationAudit(
            String code,
            String title,
            double interestRate,
            int quantity,
            double discount,
            boolean active,
            TieredAmortizationAuditStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.quantity = quantity;
        this.discount = discount;
        this.active = active;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public boolean isActive() {
        return active;
    }

    public TieredAmortizationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAmortizationAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredAmortizationAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredAmortizationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered amortization audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedValue() {
        return Math.round(interestRate * discount * 100.0) / 100.0;
    }

    public TieredAmortizationAudit copy() {
        return new TieredAmortizationAudit(code, title, interestRate, quantity, discount, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
