package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;

/** A global approval chain preference. Its code is unique within a tenant. */
public final class GlobalApprovalChainPreference {
    private String code;
    private String name;
    private final double fxRate;
    private String country;
    private String ownerId;
    private final int bookingDate;
    private final double rate;
    private int version;
    private GlobalApprovalChainPreferenceStatus status;

    public GlobalApprovalChainPreference(
            String code,
            String name,
            double fxRate,
            String country,
            String ownerId,
            int bookingDate,
            double rate,
            int version,
            GlobalApprovalChainPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.country = country;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.rate = rate;
        this.version = version;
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

    public double getFxRate() {
        return fxRate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getRate() {
        return rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public GlobalApprovalChainPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalApprovalChainPreferenceStatus status) {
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

    public boolean canMoveTo(GlobalApprovalChainPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalApprovalChainPreferenceStatus.QUEUED;
            }
            case QUEUED -> {
                return next == GlobalApprovalChainPreferenceStatus.RUNNING;
            }
            case RUNNING -> {
                return next == GlobalApprovalChainPreferenceStatus.DONE || next == GlobalApprovalChainPreferenceStatus.FAILED;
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

    public void moveTo(GlobalApprovalChainPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global approval chain preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "global approval chain preference", code);
    }

    public double netTotal() {
        return Math.round((double) version * (double) bookingDate * 100.0) / 100.0;
    }

    public GlobalApprovalChainPreference copy() {
        return new GlobalApprovalChainPreference(
                code,
                name,
                fxRate,
                country,
                ownerId,
                bookingDate,
                rate,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
