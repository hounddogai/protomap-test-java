package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card entry and its current status. */
public final class PurchaseCardEntry {
    private String code;
    private String title;
    private String region;
    private final boolean pinned;
    private String invoiceRef;
    private final int bookingDate;
    private int version;
    private final String fiscalPeriod;
    private int updatedAt;
    private final int limit;
    private final String segment;
    private PurchaseCardEntryStatus status;

    public PurchaseCardEntry(
            String code,
            String title,
            String region,
            boolean pinned,
            String invoiceRef,
            int bookingDate,
            int version,
            String fiscalPeriod,
            int updatedAt,
            int limit,
            String segment,
            PurchaseCardEntryStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.pinned = pinned;
        this.invoiceRef = invoiceRef;
        this.bookingDate = bookingDate;
        this.version = version;
        this.fiscalPeriod = fiscalPeriod;
        this.updatedAt = updatedAt;
        this.limit = limit;
        this.segment = segment;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getLimit() {
        return limit;
    }

    public String getSegment() {
        return segment;
    }

    public PurchaseCardEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardEntryStatus status) {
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

    public boolean canMoveTo(PurchaseCardEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PurchaseCardEntryStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PurchaseCardEntryStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PurchaseCardEntryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round((double) limit * (double) bookingDate * 100.0) / 100.0;
    }

    public PurchaseCardEntry copy() {
        return new PurchaseCardEntry(
                code,
                title,
                region,
                pinned,
                invoiceRef,
                bookingDate,
                version,
                fiscalPeriod,
                updatedAt,
                limit,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
