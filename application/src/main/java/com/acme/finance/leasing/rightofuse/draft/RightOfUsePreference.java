package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;

/** The record of a right of use preference and its current status. */
public final class RightOfUsePreference {
    private final String code;
    private final String name;
    private final String phone;
    private final double exposure;
    private final double rate;
    private final int bookingDate;
    private final double fxRate;
    private RightOfUsePreferenceStatus status;

    public RightOfUsePreference(
            String code,
            String name,
            String phone,
            double exposure,
            double rate,
            int bookingDate,
            double fxRate,
            RightOfUsePreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.exposure = exposure;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RightOfUsePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUsePreferenceStatus status) {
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

    public boolean canMoveTo(RightOfUsePreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == RightOfUsePreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUsePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) bookingDate + rate) * 100.0) / 100.0;
    }

    public RightOfUsePreference copy() {
        return new RightOfUsePreference(code, name, phone, exposure, rate, bookingDate, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
