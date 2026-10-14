package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a rolling vendor spend baseline and its current status. */
public final class RollingVendorSpendBaseline {
    private String code;
    private String title;
    private final double amount;
    private final double weight;
    private int createdAt;
    private RollingVendorSpendBaselineStatus status;

    public RollingVendorSpendBaseline(
            String code,
            String title,
            double amount,
            double weight,
            int createdAt,
            RollingVendorSpendBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.weight = weight;
        this.createdAt = createdAt;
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

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public RollingVendorSpendBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RollingVendorSpendBaselineStatus status) {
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

    public boolean canMoveTo(RollingVendorSpendBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingVendorSpendBaselineStatus.IN_REVIEW;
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
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RollingVendorSpendBaselineStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RollingVendorSpendBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling vendor spend baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling vendor spend baseline", code);
    }

    public double weightedLoad() {
        return Math.round(((double) createdAt - amount) * 100.0) / 100.0;
    }

    public RollingVendorSpendBaseline copy() {
        return new RollingVendorSpendBaseline(code, title, amount, weight, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
