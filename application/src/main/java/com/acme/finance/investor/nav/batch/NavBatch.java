package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;

/** One nav batch, with what the planners need to act on it. */
public final class NavBatch {
    private String code;
    private String label;
    private int expiresAt;
    private String source;
    private final double amount;
    private final String country;
    private int bookingDate;
    private NavBatchStatus status;

    public NavBatch(
            String code,
            String label,
            int expiresAt,
            String source,
            double amount,
            String country,
            int bookingDate,
            NavBatchStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.source = source;
        this.amount = amount;
        this.country = country;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public NavBatchStatus getStatus() {
        return status;
    }

    public void setStatus(NavBatchStatus status) {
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

    public boolean canMoveTo(NavBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == NavBatchStatus.EXPIRED;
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

    public void moveTo(NavBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round((amount + (double) bookingDate) * 100.0) / 100.0;
    }

    public NavBatch copy() {
        return new NavBatch(code, label, expiresAt, source, amount, country, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
