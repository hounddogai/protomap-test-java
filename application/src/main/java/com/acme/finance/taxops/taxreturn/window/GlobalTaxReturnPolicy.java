package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.text.Text;

/** The record of a global tax return policy and its current status. */
public final class GlobalTaxReturnPolicy {
    private final String code;
    private String name;
    private final double exposure;
    private int endsAt;
    private double taxRate;
    private final boolean approved;
    private GlobalTaxReturnPolicyStatus status;

    public GlobalTaxReturnPolicy(
            String code,
            String name,
            double exposure,
            int endsAt,
            double taxRate,
            boolean approved,
            GlobalTaxReturnPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.endsAt = endsAt;
        this.taxRate = taxRate;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getExposure() {
        return exposure;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public GlobalTaxReturnPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalTaxReturnPolicyStatus status) {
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

    public boolean canMoveTo(GlobalTaxReturnPolicyStatus next) {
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
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == GlobalTaxReturnPolicyStatus.REOPENED || next == GlobalTaxReturnPolicyStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == GlobalTaxReturnPolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalTaxReturnPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global tax return policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round((taxRate + exposure) * 100.0) / 100.0;
    }

    public GlobalTaxReturnPolicy copy() {
        return new GlobalTaxReturnPolicy(code, name, exposure, endsAt, taxRate, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
