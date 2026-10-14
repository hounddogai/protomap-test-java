package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.text.Text;

/** A period close estimate. Its code is unique within a tenant. */
public final class PeriodCloseEstimate {
    private String code;
    private final String title;
    private final double discount;
    private String ownerId;
    private final int windowDays;
    private String ledgerCode;
    private final String contactEmail;
    private int durationMinutes;
    private PeriodCloseEstimateStatus status;

    public PeriodCloseEstimate(
            String code,
            String title,
            double discount,
            String ownerId,
            int windowDays,
            String ledgerCode,
            String contactEmail,
            int durationMinutes,
            PeriodCloseEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.ownerId = ownerId;
        this.windowDays = windowDays;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public PeriodCloseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PeriodCloseEstimateStatus.REOPENED || next == PeriodCloseEstimateStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PeriodCloseEstimateStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PeriodCloseEstimateStatus.REOPENED || next == PeriodCloseEstimateStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) windowDays + (double) durationMinutes) * 100.0) / 100.0;
    }

    public PeriodCloseEstimate copy() {
        return new PeriodCloseEstimate(
                code,
                title,
                discount,
                ownerId,
                windowDays,
                ledgerCode,
                contactEmail,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
