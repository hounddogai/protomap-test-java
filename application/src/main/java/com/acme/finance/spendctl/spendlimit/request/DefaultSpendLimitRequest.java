package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.text.Text;

/** The record of a default spend limit request and its current status. */
public final class DefaultSpendLimitRequest {
    private final String code;
    private final String label;
    private final String counterparty;
    private final String notes;
    private final String fiscalPeriod;
    private final double amount;
    private DefaultSpendLimitRequestStatus status;

    public DefaultSpendLimitRequest(
            String code,
            String label,
            String counterparty,
            String notes,
            String fiscalPeriod,
            double amount,
            DefaultSpendLimitRequestStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.notes = notes;
        this.fiscalPeriod = fiscalPeriod;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getNotes() {
        return notes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getAmount() {
        return amount;
    }

    public DefaultSpendLimitRequestStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSpendLimitRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultSpendLimitRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DefaultSpendLimitRequestStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultSpendLimitRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default spend limit request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return amount;
    }

    public DefaultSpendLimitRequest copy() {
        return new DefaultSpendLimitRequest(code, label, counterparty, notes, fiscalPeriod, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
