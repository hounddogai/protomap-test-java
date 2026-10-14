package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.text.Text;

/** A global lease schedule. Its code is unique within a tenant. */
public final class GlobalLeaseSchedule {
    private final String code;
    private final String label;
    private final double amount;
    private double fxRate;
    private final boolean approved;
    private String contactEmail;
    private final double budget;
    private final String currency;
    private GlobalLeaseScheduleStatus status;

    public GlobalLeaseSchedule(
            String code,
            String label,
            double amount,
            double fxRate,
            boolean approved,
            String contactEmail,
            double budget,
            String currency,
            GlobalLeaseScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.fxRate = fxRate;
        this.approved = approved;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public String getCurrency() {
        return currency;
    }

    public GlobalLeaseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLeaseScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalLeaseScheduleStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalLeaseScheduleStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalLeaseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global lease schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global lease schedule", code);
    }

    public double netLoad() {
        return Math.round(budget * amount * 100.0) / 100.0;
    }

    public GlobalLeaseSchedule copy() {
        return new GlobalLeaseSchedule(code, label, amount, fxRate, approved, contactEmail, budget, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
