package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.text.Text;

/** The record of a elimination forecast and its current status. */
public final class EliminationForecast {
    private final String code;
    private final String name;
    private final String contactEmail;
    private final int bookingDate;
    private final int windowDays;
    private final String ledgerCode;
    private final String phone;
    private final boolean active;
    private final String source;
    private final int priority;
    private final int graceDays;
    private EliminationForecastStatus status;

    public EliminationForecast(
            String code,
            String name,
            String contactEmail,
            int bookingDate,
            int windowDays,
            String ledgerCode,
            String phone,
            boolean active,
            String source,
            int priority,
            int graceDays,
            EliminationForecastStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.bookingDate = bookingDate;
        this.windowDays = windowDays;
        this.ledgerCode = ledgerCode;
        this.phone = phone;
        this.active = active;
        this.source = source;
        this.priority = priority;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public String getSource() {
        return source;
    }

    public int getPriority() {
        return priority;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public EliminationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationForecastStatus status) {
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

    public boolean canMoveTo(EliminationForecastStatus next) {
        switch (status) {
            case NEW -> {
                return next == EliminationForecastStatus.DONE || next == EliminationForecastStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == EliminationForecastStatus.FAILED;
            }
            case DONE -> {
                return next == EliminationForecastStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(EliminationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) priority + (double) bookingDate) * 100.0) / 100.0;
    }

    public EliminationForecast copy() {
        return new EliminationForecast(
                code,
                name,
                contactEmail,
                bookingDate,
                windowDays,
                ledgerCode,
                phone,
                active,
                source,
                priority,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
