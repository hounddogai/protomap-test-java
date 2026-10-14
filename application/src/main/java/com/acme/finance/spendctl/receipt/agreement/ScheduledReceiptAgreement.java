package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.text.Text;

/** A scheduled receipt agreement as the receipt team keeps it. */
public final class ScheduledReceiptAgreement {
    private String code;
    private final String name;
    private final double threshold;
    private double taxRate;
    private int createdAt;
    private double principal;
    private final double cost;
    private final boolean approved;
    private ScheduledReceiptAgreementStatus status;

    public ScheduledReceiptAgreement(
            String code,
            String name,
            double threshold,
            double taxRate,
            int createdAt,
            double principal,
            double cost,
            boolean approved,
            ScheduledReceiptAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.taxRate = taxRate;
        this.createdAt = createdAt;
        this.principal = principal;
        this.cost = cost;
        this.approved = approved;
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

    public double getThreshold() {
        return threshold;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public ScheduledReceiptAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledReceiptAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledReceiptAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledReceiptAgreementStatus.DRAINING || next == ScheduledReceiptAgreementStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledReceiptAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled receipt agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((threshold + (double) createdAt) * 100.0) / 100.0;
    }

    public ScheduledReceiptAgreement copy() {
        return new ScheduledReceiptAgreement(
                code,
                name,
                threshold,
                taxRate,
                createdAt,
                principal,
                cost,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
