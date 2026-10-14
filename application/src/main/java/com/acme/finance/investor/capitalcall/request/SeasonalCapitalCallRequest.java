package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal capital call request and its current status. */
public final class SeasonalCapitalCallRequest {
    private final String code;
    private final String title;
    private final String source;
    private final double ratio;
    private final int capacity;
    private final double rate;
    private final boolean approved;
    private SeasonalCapitalCallRequestStatus status;

    public SeasonalCapitalCallRequest(
            String code,
            String title,
            String source,
            double ratio,
            int capacity,
            double rate,
            boolean approved,
            SeasonalCapitalCallRequestStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.ratio = ratio;
        this.capacity = capacity;
        this.rate = rate;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSource() {
        return source;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRate() {
        return rate;
    }

    public boolean isApproved() {
        return approved;
    }

    public SeasonalCapitalCallRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCapitalCallRequestStatus status) {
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

    public boolean canMoveTo(SeasonalCapitalCallRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(SeasonalCapitalCallRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal capital call request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal capital call request", code);
    }

    public double projectedExposure() {
        return Math.round(rate * ratio * 100.0) / 100.0;
    }

    public SeasonalCapitalCallRequest copy() {
        return new SeasonalCapitalCallRequest(code, title, source, ratio, capacity, rate, approved, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
