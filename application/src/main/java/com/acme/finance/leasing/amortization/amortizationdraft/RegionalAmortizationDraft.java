package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;

/** The record of a regional amortization draft and its current status. */
public final class RegionalAmortizationDraft {
    private final String code;
    private final String title;
    private final String glAccount;
    private final String segment;
    private final String costCenter;
    private final double taxRate;
    private final int bookingDate;
    private int revision;
    private int updatedAt;
    private RegionalAmortizationDraftStatus status;

    public RegionalAmortizationDraft(
            String code,
            String title,
            String glAccount,
            String segment,
            String costCenter,
            double taxRate,
            int bookingDate,
            int revision,
            int updatedAt,
            RegionalAmortizationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.segment = segment;
        this.costCenter = costCenter;
        this.taxRate = taxRate;
        this.bookingDate = bookingDate;
        this.revision = revision;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSegment() {
        return segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public RegionalAmortizationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAmortizationDraftStatus status) {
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

    public boolean canMoveTo(RegionalAmortizationDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalAmortizationDraftStatus.IN_PROGRESS || next == RegionalAmortizationDraftStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == RegionalAmortizationDraftStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalAmortizationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional amortization draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(taxRate * (double) updatedAt * 100.0) / 100.0;
    }

    public RegionalAmortizationDraft copy() {
        return new RegionalAmortizationDraft(
                code,
                title,
                glAccount,
                segment,
                costCenter,
                taxRate,
                bookingDate,
                revision,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
