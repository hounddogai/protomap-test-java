package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.text.Text;

/** One tax lot exception, with what the planners need to act on it. */
public final class TaxLotException {
    private String code;
    private String name;
    private int bookingDate;
    private String fiscalPeriod;
    private String channel;
    private double exposure;
    private int startsAt;
    private int revision;
    private final String reviewer;
    private final int priority;
    private TaxLotExceptionStatus status;

    public TaxLotException(
            String code,
            String name,
            int bookingDate,
            String fiscalPeriod,
            String channel,
            double exposure,
            int startsAt,
            int revision,
            String reviewer,
            int priority,
            TaxLotExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.fiscalPeriod = fiscalPeriod;
        this.channel = channel;
        this.exposure = exposure;
        this.startsAt = startsAt;
        this.revision = revision;
        this.reviewer = reviewer;
        this.priority = priority;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getPriority() {
        return priority;
    }

    public TaxLotExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotExceptionStatus status) {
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

    public boolean canMoveTo(TaxLotExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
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
                return next == TaxLotExceptionStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) revision - exposure) * 100.0) / 100.0;
    }

    public TaxLotException copy() {
        return new TaxLotException(
                code,
                name,
                bookingDate,
                fiscalPeriod,
                channel,
                exposure,
                startsAt,
                revision,
                reviewer,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
