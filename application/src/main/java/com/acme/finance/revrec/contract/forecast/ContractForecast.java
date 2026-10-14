package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a contract forecast and its current status. */
public final class ContractForecast {
    private final String code;
    private final String label;
    private final int bookingDate;
    private final String reviewer;
    private final boolean visible;
    private final String title;
    private final double cost;
    private ContractForecastStatus status;

    public ContractForecast(
            String code,
            String label,
            int bookingDate,
            String reviewer,
            boolean visible,
            String title,
            double cost,
            ContractForecastStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.reviewer = reviewer;
        this.visible = visible;
        this.title = title;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public ContractForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ContractForecastStatus status) {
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

    public boolean canMoveTo(ContractForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ContractForecastStatus.REVOKED || next == ContractForecastStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == ContractForecastStatus.REVOKED;
            }
            case REVOKED -> {
                return next == ContractForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ContractForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round(cost * (double) bookingDate * 100.0) / 100.0;
    }

    public ContractForecast copy() {
        return new ContractForecast(code, label, bookingDate, reviewer, visible, title, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
