package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;

/** A attestation forecast. Its code is unique within a tenant. */
public final class AttestationForecast {
    private String code;
    private String name;
    private int bookingDate;
    private final String reviewer;
    private final int tenorDays;
    private final double cost;
    private final String source;
    private final String title;
    private AttestationForecastStatus status;

    public AttestationForecast(
            String code,
            String name,
            int bookingDate,
            String reviewer,
            int tenorDays,
            double cost,
            String source,
            String title,
            AttestationForecastStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.reviewer = reviewer;
        this.tenorDays = tenorDays;
        this.cost = cost;
        this.source = source;
        this.title = title;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public String getTitle() {
        return title;
    }

    public AttestationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationForecastStatus status) {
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

    public boolean canMoveTo(AttestationForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AttestationForecastStatus.GRANTED || next == AttestationForecastStatus.REVOKED;
            }
            case GRANTED -> {
                return next == AttestationForecastStatus.REVOKED || next == AttestationForecastStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round(((double) bookingDate + (double) tenorDays) * 100.0) / 100.0;
    }

    public AttestationForecast copy() {
        return new AttestationForecast(code, name, bookingDate, reviewer, tenorDays, cost, source, title, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
